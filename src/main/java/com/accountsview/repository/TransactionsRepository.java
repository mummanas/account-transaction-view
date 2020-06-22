package com.accountsview.repository;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.accountsview.entity.Transactions;

/*
 * TransactionsRepository Interface
 * @ author Srinivasa
 */
@Repository
public interface TransactionsRepository extends JpaRepository<Transactions, Integer> {

	Logger logger = LoggerFactory.getLogger("TransactionsRepository.class");

	// to handle n+1 issue
	@Override
	@EntityGraph(attributePaths = { "account" })
	List<Transactions> findAll();

	@Query("select t from Transactions t where t.account.accountNumber=:accountNumber")
	//@Query("select t from Transactions t, Accounts a where t.account.accountNumber=a.accountNumber and t.account.accountNumber=:accountNumber")
	List<Transactions> findAllTransactionsByAccountId(@Param("accountNumber") Integer accountNumber);

}
