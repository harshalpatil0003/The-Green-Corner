package com.example.The.Green.Corner.Services;

import java.util.List;
import java.util.Optional;
import  org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.The.Green.Corner.Entity.Plant;
import com.example.The.Green.Corner.Entity.Reviews;
import com.example.The.Green.Corner.Repository.PlantRepository;
import com.example.The.Green.Corner.Repository.ReviewRepository;

@Service
public class PlantServices {
	@Autowired
	private PlantRepository plantrepo;
	
	@Autowired
	private ReviewRepository reviewRepository;
	
	public Plant addPlant(Plant plant) {
		return plantrepo.save(plant);
	}
	
	public List<Plant> getAll(){
		return plantrepo.findAll();
	}
	
	public Optional<Plant> findPlantById(int id) {
		return plantrepo.findById(id);
	}
	
	 public Reviews addPlantReview(int plantId, Reviews review) {
		 Plant plant = plantrepo.findById(plantId)
	                .orElseThrow(() -> new RuntimeException("Plant not found with id: " + plantId));

	        // Save review first
	        Reviews savedReview = reviewRepository.save(review);

	        // Add review to the plant and save
	        plant.getReviews().add(savedReview);
	        plantrepo.save(plant);

	        return savedReview;
	    }
	
	 public Page<Plant> getPlants(int page, int size){
		 Pageable pageable=PageRequest.of(page, size);
		 return plantrepo.findAll(pageable);
	 }
	
	
}
