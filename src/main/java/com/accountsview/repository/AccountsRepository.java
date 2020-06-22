package com.accountsview.repository;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.accountsview.entity.Accounts;

/*
 * AccountsRepository Interface
 * @ author Srinivasa
 */
@Repository
public interface AccountsRepository extends CrudRepository<Accounts, Integer> {

	Logger logger = LoggerFactory.getLogger("AccountsRepository.class");

	// to handle n+1 issue
	@Override
	@EntityGraph(attributePaths = { "transactions" })
	List<Accounts> findAll();

}
