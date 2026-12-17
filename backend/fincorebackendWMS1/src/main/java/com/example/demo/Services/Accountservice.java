package com.example.demo.Services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Account;
import com.example.demo.entity.Customer;
import com.example.demo.repository.Accountreposttory;
import com.example.demo.repository.Customerrepository;
import com.example.demo.repository.Customerrepository;

@Service
public class Accountservice {

	private final Accountreposttory accrep;
	private final Customerrepository curp;
	
	public Accountservice(Accountreposttory accrep,Customerrepository curp) {
		this.accrep=accrep;
		this.curp=curp;
	}
	public Account crateAccount(Account account) {
		if (account.getCustomer() == null) {
            throw new RuntimeException("Customer ID is required");
        }

        Long customerId = account.getCustomer().getId();

        Customer customer = curp.findById(customerId)
                .orElseThrow(() ->
                    new RuntimeException("Customer not found"));

        account.setCustomer(customer);
		return accrep.save(account);
	}
	public List<Account>getAllAccounts(){
		return accrep.findAll();
	}
	public Optional<Account> getAccountBYID(Long id){
		return accrep.findById(id);
	}
	public List<Account> getAccountByCustomerID(Long customerid){
		return accrep.findByCustomer_Id(customerid);
	}
	public BigDecimal getBalance(Long accountId){
		Account account =accrep.findById(accountId)
				.orElseThrow(()->new RuntimeException("ACCOUNT IS NOT FOUND<TRY AGAIN"));
		return account.getBalance();
	}
}

