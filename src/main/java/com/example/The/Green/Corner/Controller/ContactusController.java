package com.example.The.Green.Corner.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.The.Green.Corner.Entity.ContactUs;
import com.example.The.Green.Corner.Services.ContactusService;

@RestController
public class ContactusController {

	@Autowired
	private ContactusService contactusService;
	
	@PostMapping("/contact")
	public ResponseEntity<ContactUs> addContact(@RequestBody ContactUs contactUs){
		return ResponseEntity.status(HttpStatus.CREATED).body(contactusService.createContact(contactUs));
	}
}
