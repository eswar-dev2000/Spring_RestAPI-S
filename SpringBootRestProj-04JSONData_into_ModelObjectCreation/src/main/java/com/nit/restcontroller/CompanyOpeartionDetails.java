package com.nit.restcontroller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.Company;

@RestController
@RequestMapping("/Customer-api")
public class CompanyOpeartionDetails {
	@PostMapping("/Company-register")
	public ResponseEntity<Company> registerCustomer(@RequestBody Company comp){
		System.out.println("CompanyOpeartionDetails.registerCustomer()");
		System.out.println("Received Company Object: " + comp);
		return new ResponseEntity<Company>(comp,HttpStatus.CREATED);
	}

}
