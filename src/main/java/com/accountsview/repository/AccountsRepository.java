package com.accountsview.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.accountsview.entity.Accounts;

/*
 * AccountsRepository Interface
 * @ author Srinivasa
 */
@Repository
public interface AccountsRepository extends JpaRepository<Accounts, Integer> {

	// to handle n+1 issue
	
	@Override
	@EntityGraph(attributePaths = { "transactions" })
	List<Accounts> findAll();

}
