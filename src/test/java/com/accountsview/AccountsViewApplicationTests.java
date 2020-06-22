package com.accountsview;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.accountsview.constants.AppConstants;
import com.accountsview.entity.Accounts;
import com.accountsview.entity.Transactions;
import com.accountsview.repository.AccountsRepository;
import com.accountsview.repository.TransactionsRepository;

/*
 *  JUnit Test cases for AccountsViewApplication
 *  @ Author Srinivasa
 */

@RunWith(SpringRunner.class)
@DataJpaTest
public class AccountsViewApplicationTests {

	Logger logger = LoggerFactory.getLogger("AccountsViewApplicationTests.class");

	@Autowired
	private AccountsRepository accountRepository;

	@Autowired
	private TransactionsRepository transactionsRepository;

	@Test
	public void testFindAll() {
		List<Accounts> allAccounts = accountRepository.findAll();
		assertThat(allAccounts.size() == 3);
	}

	@Test
	public void testFindOne() {
		Optional<Accounts> account = accountRepository.findById(100001);
		assertThat(account.get().getAccountName() == "Account1");
	}

	@Test
	public void testSave() {
		double amt = 10.0;
		List<Transactions> transactions = null;
		Accounts newAccount = accountRepository.save(
				new Accounts(1, "Account1", AppConstants.CURRENT, new Date(), AppConstants.INR, amt, transactions));
		Optional<Accounts> searchedAccount = accountRepository.findById(1);
		assertThat(newAccount.getAccountNumber() == searchedAccount.get().getAccountNumber());
	}

	@Test
	public void testDelete() {
		Optional<Accounts> account = accountRepository.findById(100001);
		accountRepository.deleteById(account.get().getAccountNumber());
		Optional<Accounts> searchAccount = accountRepository.findById(10001);
		assertThat(searchAccount == null);
	}

	@Test
	public void testFindAllTrasanctions() {
		List<Transactions> allTransactions = transactionsRepository.findAll();
		assertThat(allTransactions.size() == 6);
	}

	@Test
	public void testFindOneTransaction() {
		Optional<Transactions> transactions = transactionsRepository.findById(101);
		assertThat(transactions.get().getAccount().getAccountNumber() == 100001);
	}

}
