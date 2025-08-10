package com.nt.rest;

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
@RequestMapping("/cusomer-api")
public class CustomerOperationsController {
	
	@PostMapping("/save")
	public ResponseEntity<String> saveCustomer()
	{
		return new ResponseEntity<String>("customer is saved",HttpStatus.CREATED);
	}
	
	
	@GetMapping("/report")
	public ResponseEntity<String> showCustomer()
	{
		return new ResponseEntity<String>("Customer data is reterived",HttpStatus.OK);
	}
	
	
	@PutMapping("/update")
	public ResponseEntity<String> updateCustomer()
	{
		System.out.println("CustomerOperationsController.updateCustomer()");
		return new ResponseEntity<String>("Customer data is updated",HttpStatus.OK);
	}
	
	
	@PatchMapping("/updateMail")
	public ResponseEntity<String> updateCustomerEmail()
	{
		System.out.println("CustomerOperationsController.updateCustomerEmail()");
		return new ResponseEntity<String>("Customer email id is modified",HttpStatus.OK);
	}
	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteCustomer()
	{
		System.out.println("CustomerOperationsController.deleteCustomer()");
		return new ResponseEntity<String>("Customer is deleted",HttpStatus.OK);
	}
	

}
