package com.nit.restcontroller;

import org.springframework.http.HttpStatus;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer-api")
public class CustomerOperationController {
	/*@GetMapping("/report")
	public ResponseEntity<String> showreport(@RequestParam int sno,
			                                 @RequestParam String sname,
			                                 @RequestParam String addrs){
		System.out.println("CustomerOperationController.showreport()::"+sno+"....."+sname+"....."+addrs);
		 String response = "Data received -> Sno: " + sno + ", Name: " + sname + ", Address: " + addrs;
	
		    return new ResponseEntity<>(response, HttpStatus.OK);
	}*/
	
	
	
	
	
	
	/*@GetMapping("/report")
	public ResponseEntity<String> showReport(@RequestParam(required = false) Integer sno,
			                                 @RequestParam String sname,
			                                 @RequestParam String addrs){
		System.out.println("CustomerOperationController.showReport()::"+sno+"......"+sname+"......"+addrs);
		String response = "Data received -> Sno: " + sno + ", Name: " + sname + ", Address: " + addrs;

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}*/
	
	
	
    	@GetMapping("/report")
	public ResponseEntity<String> showReport(@RequestParam(required = false,defaultValue ="1001") Integer sno,
			                                 @RequestParam String sname,
			                                 @RequestParam String addrs){
		System.out.println("CustomerOperationController.showReport()::"+sno+"......"+sname+"......"+addrs);
		String response = "Data received -> Sno: " + sno + ", Name: " + sname + ", Address: " + addrs;

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	
	
	
	/*@GetMapping("/report/{sno}/{sname}/{addrs}")
	public String response(@PathVariable Integer sno,
			               @PathVariable String sname,
			               @PathVariable String addrs) {
		System.out.println("CustomerOperationController.response()::"+sno+".........."+sname+"......."+addrs);
		return sno+"..."+sname+"..."+addrs;
		
	}*/
	
	
	
	
	/*@GetMapping("/report/sno/{sname}/{addrs}")
	public String response(
			               @PathVariable String sname,
			               @PathVariable String addrs) {
		 int sno=1001;
		System.out.println("CustomerOperationController.response()::"+sno+".........."+sname+"......."+addrs);
		return sno+"..."+sname+"..."+addrs;
		
	}*/
	
	
	
	
	/*@GetMapping("/report/1001/{sname}/{addrs}")
	public String response(
			               @PathVariable String sname,
			               @PathVariable String addrs) {
		 int sno=1001;
		System.out.println("CustomerOperationController.response()::"+sno+".........."+sname+"......."+addrs);
		return sno+"..."+sname+"..."+addrs;
		
	}*/

}