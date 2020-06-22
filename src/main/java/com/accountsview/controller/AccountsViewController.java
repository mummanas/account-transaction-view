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

import com.accountsview.entity.Accounts;
import com.accountsview.service.AccountsService;

import io.swagger.annotations.Api;

/*
 * AccountsView Controller
 * @ author Srinivasa
 */

@Api(value = "AccountsView Controller")
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/accountsview/accounts")
public class AccountsViewController {

	Logger logger = LoggerFactory.getLogger("AccountsViewController.class");

	@Autowired
	private AccountsService accountsService;

	// to retrieve all the accounts details
	@GetMapping()
	public List<Accounts> retrieveAllAccounts() {
		return accountsService.getAccountsDetails();
	}

	// to retrieve retrieveAccount based on an account
	@GetMapping(path = "/{accountNumber}")
	private Optional<Accounts> retrieveAccount(@PathVariable int accountNumber) {
		Optional<Accounts> account = accountsService.getAccountById(accountNumber);
		return account;
	}

}
