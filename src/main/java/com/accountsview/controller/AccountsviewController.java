package com.accountsview.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.accountsview.entity.Accounts;
import com.accountsview.exception.NoAccountsException;
import com.accountsview.repository.AccountsRepository;

import io.swagger.annotations.Api;

/*
 * Accountsview Controller
 * @ author Srinivasa
 */


@Api(value = "Accountsview Controller")
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/accountsview/accounts")
public class AccountsviewController {

	@Autowired
	private AccountsRepository accountRepository;

	// to retrieve all the account details
	@GetMapping()
	public List<Accounts> retrieveAllAccounts() {
		return accountRepository.findAll();
	}

	// to retrieve all transactions details for a specific account
	@GetMapping(path = "/{accountNumber}")
	public Optional<Accounts> retrieveAccount(@PathVariable int accountNumber) {
		Optional<Accounts> account = accountRepository.findById(accountNumber);
		if (!account.isPresent()) {
			throw new NoAccountsException("accountNumber: " + accountNumber);
		}
		return account; 
	}

}
