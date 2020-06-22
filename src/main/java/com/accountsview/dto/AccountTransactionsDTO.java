package com.accountsview.dto;

import java.util.List;
import java.util.Optional;

import com.accountsview.entity.Accounts;
import com.accountsview.entity.Transactions;

public class AccountTransactionsDTO {

	private Optional<Accounts> account;
	private List<Transactions> transactions;

	public List<Transactions> getTransactions() {
		return transactions;
	}

	public void setTransactions(List<Transactions> transactions) {
		this.transactions = transactions;
	}

	public Optional<Accounts> getAccount() {
		return account;
	}

	public void setAccount(Optional<Accounts> account) {
		this.account = account;
	}

}