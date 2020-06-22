package com.accountsview.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.accountsview.entity.Transactions;

/*
 * TransactionsRepository Interface
 * @ author Srinivasa
 */
@Repository
public interface TransactionsRepository extends JpaRepository<Transactions, Integer> {

	// to handle n+1 issue
	@Override
	@EntityGraph(attributePaths = { "account" })
	List<Transactions> findAll();
}
