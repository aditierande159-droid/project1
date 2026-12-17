package com.example.demo.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table(name="Accout1")
public class Account {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@Column(name="account_number",unique=true,nullable=false)
	private String accountnumber;
	@Column(name="account_type")
	private String acccounttype;
	@Column(name="balance")
	private BigDecimal balance;
	@Column(name="status")
	private String status;
	@Column(name="creted_at")
	private LocalDateTime cretedAt;
	@ManyToOne
	@JoinColumn(name="customer-id",nullable=false)
	private Customer customer;
	
	public Account(){	
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAccountnumber() {
		return accountnumber;
	}

	public void setAccountnumber(String accountnumber) {
		this.accountnumber = accountnumber;
	}

	public String getAcccounttype() {
		return acccounttype;
	}

	public void setAcccounttype(String acccounttype) {
		this.acccounttype = acccounttype;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getCretedAt() {
		return cretedAt;
	}

	public void setCretedAt(LocalDateTime cretedAt) {
		this.cretedAt = cretedAt;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	
	
}
