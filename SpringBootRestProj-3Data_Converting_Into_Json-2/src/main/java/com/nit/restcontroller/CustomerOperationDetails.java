package com.nit.restcontroller;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.Company;
import com.nit.model.Customer;

@RestController
@RequestMapping("/Customer-api")
public class CustomerOperationDetails {
	@GetMapping("/CustomerDetails")
	public ResponseEntity<Customer> showDetails() {
		// creating customer object
		Customer cust = new Customer(1001, "ESWAR", 10000.00, new String[] { "RED", "BLACK", "PINK"},
				List.of("Dhyam", "Bangaram"), Set.of(7075040386L, 9581030016L, 7075029502L),
				Map.of("aadhar", "23456789", "pan", "34567"), new Company("IKEA", "HYD", "Manager", 10));
		System.out.println(cust);
		return new ResponseEntity<Customer>(cust,HttpStatus.OK);
	}

}
