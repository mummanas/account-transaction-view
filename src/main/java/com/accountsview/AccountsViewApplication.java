package com.accountsview;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 *  Spring Boot Class for AccountsViewApplication
 *  @ Author Srinivasa
 */

@SpringBootApplication
public class AccountsViewApplication {

	Logger logger = LoggerFactory.getLogger("AccountsViewApplication.class");

	public static void main(String[] args) {
		SpringApplication.run(AccountsViewApplication.class, args);
	}
}
