package com.nit.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/messageapi")        //global path
public class CoustmerOperationController {
	@GetMapping("/report")
	public ResponseEntity<String> showControllerReport(){
		System.out.println("CoustmerOperationController.showControllerReport()");
		return new ResponseEntity<String>("FRim GET-show Report Method",HttpStatus.OK);
	}
	
	
	
	@PostMapping("/register")
	public ResponseEntity<String> registerCustomer(){
		System.out.println("CoustmerOperationController.registerCustomer()");
		return new ResponseEntity<String>("From POST-RegisterCustomer Method",HttpStatus.OK);
	}
	
	
	@PutMapping("/update")
	public ResponseEntity<String> updateCustomer(){
		System.out.println("CoustmerOperationController.updateCustomer()");
		return new ResponseEntity<String>("From PUT-Update Customer Method",HttpStatus.OK);
	}
	
	
	
	@PatchMapping("/modify")
	public ResponseEntity<String> updateCustomerByNo(){
		System.out.println("CoustmerOperationController.updateCustomerByNo()");
		return new ResponseEntity<String>("From PATCH-UpdateCustomerByNO Method",HttpStatus.OK);
	}
	
	
	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteCustomer(){
		System.out.println("CoustmerOperationController.deleteCustomer()");
		return new ResponseEntity<String>("From DELETE-Delete the customer Method",HttpStatus.OK);
	}

}
