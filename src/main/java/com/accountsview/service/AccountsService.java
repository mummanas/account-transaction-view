package com.accountsview.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.accountsview.entity.Accounts;
import com.accountsview.exception.NoAccountsException;
import com.accountsview.repository.AccountsRepository;

/*
 * AccountsService
 * @ author Srinivasa
 */

@Service
public class AccountsService {

	Logger logger = LoggerFactory.getLogger("AccountsRepositoryService.class");

	@Autowired
	private AccountsRepository accountRepository;

	public List<Accounts> getAccounts() {
		return accountRepository.findAll();
	}

	public List<Accounts> getAccountsDetails() {
		List<Accounts> accounts = accountRepository.findAll();
		return accounts;
	}

	public Optional<Accounts> getAccountById(int accountNumber) {

		Optional<Accounts> account = accountRepository.findById(accountNumber);
		if (!account.isPresent()) {
			logger.error("accountNumber does not exist {} ", accountNumber);
			throw new NoAccountsException("accountNumber does not exist " + accountNumber);

		}
		return account;
	}
}
