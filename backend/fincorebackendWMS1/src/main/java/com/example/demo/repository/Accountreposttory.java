package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Account;

public interface Accountreposttory extends JpaRepository<Account,Long> {

		    List<Account> findByCustomer_Id(Long customerId);

	}

