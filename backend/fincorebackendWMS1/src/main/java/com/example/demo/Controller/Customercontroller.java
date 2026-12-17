package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Services.Customerservice;
import com.example.demo.entity.Customer;

@RestController
@RequestMapping("/api/customers")
public class Customercontroller {
	
	private final Customerservice cusv;
	
	public Customercontroller(Customerservice cusv) {
		this.cusv=cusv;
	}
		@PostMapping
		public Customer createCustomer(@RequestBody Customer customer) {
		return cusv.createCustomer(customer);
	}
		@GetMapping
		public List<Customer> getAllCustomers(){
			return cusv.getAllCustomers();
		}
		public ResponseEntity<Customer>getCustomerById(@PathVariable Long id){
			return cusv.getCustomerById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
		}


}