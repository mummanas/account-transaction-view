package com.accountsview.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/*
 * NoTransactionsException Class
 * @ author Srinivasa
 */

@ResponseStatus(HttpStatus.NOT_FOUND)
public class NoTransactionsException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public NoTransactionsException(String message) {
		super(message);
	}
}
