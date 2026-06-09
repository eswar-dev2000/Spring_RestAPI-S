package com.nit.restcontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.Customer;

@RestController
@RequestMapping("/showdata")
public class CustomerOperationDetails {
	@GetMapping("/customer")
	public Customer showDetails() {
		Customer cust=new Customer(1001,"ESWAR","HYD",10000.00);
		System.out.println("CustomerOperationDetails.showDetails()");
		return cust;
	}

}
