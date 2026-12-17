package com.example.demo.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Customer;
import com.example.demo.repository.Customerrepository;

@Service
public class Customerservice {
	@Autowired
	private final Customerrepository curp;
	
	public Customerservice(Customerrepository curp) {
		this.curp = curp;
	}
	
	public Customer createCustomer(Customer customer) {
		return curp.save(customer);
	}
	public List<Customer> getAllCustomers(){
		return curp.findAll();
	}
	public Optional<Customer> getCustomerById(Long id){
		return curp.findById(id);
	}
}
