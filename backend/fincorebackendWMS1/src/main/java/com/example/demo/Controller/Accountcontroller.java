package com.example.demo.Controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Services.Accountservice;
import com.example.demo.entity.Account;

@RestController
@RequestMapping("api/account")
public class Accountcontroller {
	private final Accountservice acsv;
	
	public Accountcontroller(Accountservice acsv) {
		this.acsv=acsv;
	}
	@PostMapping
	public Account createAccount(@RequestBody Account account) {
		return acsv.crateAccount(account);
	}@GetMapping
	public List<Account>getAllAccount(){
		return acsv.getAllAccounts();
	}@GetMapping("api/account/{accountId}")
	public ResponseEntity<Account>getAccountById(@PathVariable Long id){
		return acsv.getAccountBYID(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}
	@GetMapping("/customer/{customerId}")
	public ResponseEntity<List<Account>> getAccountByCustomerID(
			@PathVariable Long customerId){
		  List<Account> accounts =
		            acsv.getAccountByCustomerID(customerId);

		    return ResponseEntity.ok(accounts);
	}	
	@GetMapping("/{accountId}/balance")
	public ResponseEntity<BigDecimal> getAccountBalance(
	        @PathVariable Long accountId) {

	    BigDecimal balance = acsv.getBalance(accountId);

	    return ResponseEntity.ok(balance);
	}
}
