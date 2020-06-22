package com.accountsview.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.accountsview.entity.Transactions;
import com.accountsview.service.TransactionsService;

import io.swagger.annotations.Api;

/*
 * TrasantionsViewController
 * @ author Srinivasa
 */

@Api(value = "TrasantionsViewController Controller")
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/trasantionsview/trasantions")
public class TrasantionsViewController {

	Logger logger = LoggerFactory.getLogger("TrasantionsViewController.class");

	@Autowired
	private TransactionsService transactionsService;

	// to retrieve all the transactions details
	@GetMapping()
	public List<Transactions> retrieveAllTransactions() {
		return transactionsService.getTransactions();
	}

	// to retrieve transactions based on a transaction id
	@GetMapping(path = "/{transactionsId}")
	private Optional<Transactions> retrieveAccount(@PathVariable int transactionsId) {
		Optional<Transactions> transaction = transactionsService.getTransactionsById(transactionsId);
		return transaction;
	}

}
