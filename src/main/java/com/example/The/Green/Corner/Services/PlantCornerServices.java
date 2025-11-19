package com.example.The.Green.Corner.Services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.The.Green.Corner.Entity.Cart;
import com.example.The.Green.Corner.Entity.User;
import com.example.The.Green.Corner.Repository.PlantCornerRepository;

@Service
public class PlantCornerServices {

	@Autowired
	private PlantCornerRepository therepo;
	
	public User signup(User user) {
		 Cart cart=new Cart();
		 user.setCart(cart);
		return therepo.save(user);
	}
	
	public Optional<User> signin(String email, String password) {
		
		User user = therepo.findByEmail(email);
		
		if (user!=null && user.getPassword().equals(password)) {
			
			return Optional.of(user);
		}
		else {
			return null;
		}
	}
	
	public Optional<User> findByIdUser(int id) {
		return therepo.findById(id);
	}
	
	public User updateUser(int id, User users) {
		Optional<User> user=therepo.findById(id);
		if (user.isPresent()) {
			return therepo.save(users);
		}
		return null;
	}
	
	public String deleteUser(int id) {
		Optional<User> user= therepo.findById(id);
		if (user.isPresent()) {
			therepo.deleteById(id);
			return "User Deleted";
		}
		return "User not found";
	}
}
