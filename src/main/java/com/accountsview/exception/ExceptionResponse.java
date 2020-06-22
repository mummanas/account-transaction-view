package com.accountsview.exception;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/*
 * ExceptionResponse
 * @ author Srinivasa
 */

public class ExceptionResponse {

	private String message;
	private String details;
	private Date timestamp;

	Logger logger = LoggerFactory.getLogger("ExceptionResponse.class");

	public ExceptionResponse(String message, String details, Date timestamp) {
		super();
		this.message = message;
		this.details = details;
		this.timestamp = timestamp;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	public Date getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Date timestamp) {
		this.timestamp = timestamp;
	}

}
