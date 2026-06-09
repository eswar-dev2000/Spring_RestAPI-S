package com.nit.restcontroller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.Company;
import com.nit.model.Customer;

@RestController
@RequestMapping("/Company-api")
public class CompanyOperationDetails {
	@PostMapping("/Company-register")
	public String companyregister(@RequestBody Company comp) {
		System.out.println("CompanyOperationDetails.companyregister()");
		System.out.println(comp);
		return "Company Register Successful"+comp;
	} 
	
	@PostMapping("/Customer-register")
	public String customerregister(@RequestBody Customer comp) {
		System.out.println("CompanyOperationDetails.employeeregister()");
		System.out.println(comp);
		return "Customer Details is Successful Registered"+comp;
	}

}
