package com.example.The.Green.Corner.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.The.Green.Corner.Entity.Cart;
import com.example.The.Green.Corner.Entity.Plant;
import com.example.The.Green.Corner.Entity.Reviews;
import com.example.The.Green.Corner.Services.CartService;
import com.example.The.Green.Corner.Services.PlantServices;

@RestController
public class PlantController {

	@Autowired
	private PlantServices plantServices;
	
	@Autowired
	private CartService cartService;
	
	@PostMapping("/plant")
	public ResponseEntity<Plant> addPlant(@RequestBody Plant plant){
		return ResponseEntity.status(HttpStatus.CREATED).body(plantServices.addPlant(plant));
	}
	
	@GetMapping("/plant/findall")
	public ResponseEntity<List<Plant>> getAll(){
		return ResponseEntity.status(HttpStatus.OK).body(plantServices.getAll());
	}
	
	@PostMapping("/plant/{id}/review")
	public ResponseEntity<Reviews> addPlantReviews(@RequestBody Reviews reviews, @PathVariable int id){
		return ResponseEntity.status(HttpStatus.CREATED).body(plantServices.addPlantReview(id, reviews));
	}
	
	
	@PostMapping("/addToCart/{plantId}/user/{userId}")
	public ResponseEntity<Cart> addTOCart(@PathVariable int plantId, @PathVariable int userId){
	return ResponseEntity.status(HttpStatus.CREATED).body(cartService.addPlantToCart(plantId, userId));
	}
	
	@GetMapping("/page")
	public ResponseEntity<Page<Plant>> getPlants(@RequestParam (defaultValue = "0") int page, @RequestParam (defaultValue = "6") int size){
		return  ResponseEntity.status(HttpStatus.OK).body(plantServices.getPlants(page, size));
	}
}
