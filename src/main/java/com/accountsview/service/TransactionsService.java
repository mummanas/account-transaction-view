package com.accountsview.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.accountsview.entity.Transactions;
import com.accountsview.exception.NoTransactionsException;
import com.accountsview.repository.TransactionsRepository;

/*
 * TransactionsService
 * @ author Srinivasa
 */

@Service
public class TransactionsService {

	Logger logger = LoggerFactory.getLogger("TransactionsRepository.class");

	@Autowired
	private TransactionsRepository transactionsRepository;

	public List<Transactions> getTransactions() {
		return transactionsRepository.findAll();

	}

	public Optional<Transactions> getTransactionsById(int transactionsId) {
		Optional<Transactions> transaction = transactionsRepository.findById(transactionsId);
		if (!transaction.isPresent()) {
			logger.error("transaction does not exist {} ", transactionsId);
			throw new NoTransactionsException("transactionsId does not exist " + transactionsId);
		}
		return transaction;
	}

	public List<Transactions> findAllTransactionsByAccountId(int accountNumber) {
		List<Transactions> transaction = transactionsRepository.findAllTransactionsByAccountId(accountNumber);
		return transaction;
	}
}
