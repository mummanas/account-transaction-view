package com.accountsview.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/*
 * NoAccountsException Controller
 * @ author Srinivasa
 */

@ResponseStatus(HttpStatus.NOT_FOUND)
public class NoAccountsException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public NoAccountsException(String message) {
		super(message);
	}
}
