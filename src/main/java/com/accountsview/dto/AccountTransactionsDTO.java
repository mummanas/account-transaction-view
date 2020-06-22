package com.accountsview.dto;

import java.util.List;

import com.accountsview.entity.Accounts;
import com.accountsview.entity.Transactions;

public class AccountTransactionsDTO {

	private Accounts account;
	private List<Transactions> transactions;

	public List<Transactions> getTransactions() {
		return transactions;
	}

	public void setTransactions(List<Transactions> transactions) {
		this.transactions = transactions;
	}

	public Accounts getAccount() {
		return account;
	}

	public void setAccount(Accounts account) {
		this.account = account;
	}

}