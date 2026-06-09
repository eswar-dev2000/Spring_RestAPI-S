package com.nit.restcontroller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.Customer;

@RestController
@RequestMapping("/customer-api")
public class CustomerOperationController {

	@GetMapping("/customerDetail")
	public ResponseEntity<Customer> showData() {
		Customer cust = new Customer(1001, "ESWAR", 10000.0);
		System.out.println(cust);
		return new ResponseEntity<Customer>(cust, HttpStatus.OK);

	}

}
