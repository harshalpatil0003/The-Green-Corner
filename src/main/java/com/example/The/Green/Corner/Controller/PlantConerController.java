package com.example.The.Green.Corner.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.The.Green.Corner.Entity.User;
import com.example.The.Green.Corner.Services.PlantCornerServices;

@RestController
public class PlantConerController {

	@Autowired
	private PlantCornerServices theService;
	
	@PostMapping("/user/signup")
	public ResponseEntity<User> addUser(@RequestBody User user) {
		return ResponseEntity.status(HttpStatus.CREATED).body(theService.signup(user));
	}
	
	@PostMapping("/user/signin")
	public ResponseEntity<Optional<User>> getUser(@RequestBody User user){
		return ResponseEntity.status(HttpStatus.OK).body(theService.signin(user.getEmail(), user.getPassword()));
	}
	
}
