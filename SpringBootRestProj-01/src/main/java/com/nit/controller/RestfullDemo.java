package com.nit.controller;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/RestProj-01")   //global path
public class RestfullDemo {
	@GetMapping("/Demo")         //method path
public ResponseEntity<String> showMessage(){
	//get System Date and time
	LocalDateTime idt=LocalDateTime.now();
	//Generate Wish Message
	String msg=null;
	int hours=idt.getHour();
	if(hours<12)
		msg="Good Morning";
	else if(hours<16)
		msg="Good Afternoon";
	else if(hours<20)
		msg="Good Evening";
	else
		msg="Good Night";
	//creating and return method Response Entity Object having response contant and status code
	ResponseEntity<String>showMessage=new ResponseEntity<String>(msg,HttpStatus.OK);
	return showMessage;
}
}
