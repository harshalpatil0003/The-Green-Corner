package com.example.The.Green.Corner.Services;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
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
	
	public Plant updatePlant(int id, Plant plant) {
		Optional<Plant> plants= plantrepo.findById(id);
		if (plants.isPresent()) {
			return plantrepo.save(plant);
		}
		return null;
	}
	
	public String deletePlant(int id) {
		Optional<Plant> plant=plantrepo.findById(id);
		if (plant.isPresent()) {
			plantrepo.deleteById(id);
			return"Plant deleted Successfully";
		}
		return "Plant not found";
	}
	
	 public Plant addPlantReview(int plantId, Reviews review) {
		 Optional<Plant> plant = plantrepo.findById(plantId);
	     if(plant.isPresent()) {
	    	 Plant found = plant.get();
	    	 found.getReviews().add(review);
	    	 return plantrepo.save(found);
	     }
		  return null;
	  }
	 
	 public Plant addEquipReview(int equipId, Reviews review) {
		 Optional<Plant> equip = plantrepo.findById(equipId);
	     if(equip.isPresent()) {
	    	 Plant found = equip.get();
	    	 found.getReviews().add(review);
	    	 return plantrepo.save(found);
	     }
		  return null;
	  }
	 
	 
	 public List<Plant> findPlantByRating(double rating) {
	        if (rating < 5.0) {
	            List<Plant> found = plantrepo.findByRating(rating, (rating + 0.9));
	            return found;
	        } else {
	            List<Plant> found = plantrepo.findByRating5(rating);
	            return found;
	        }
	 }
	
	 public Page<Plant> getPlants(int page, int size){
		 Pageable pageable=PageRequest.of(page, size);
		 return plantrepo.findAll(pageable);
	 }
	 
	 public String payment(double amt) {
		 return "upi://pay?"+ "pa=" + "harshalpatilcsn2020@okaxis" + "&pn=" + "Harshal"+ "&am=" + amt+ "&cu=INR"+ "&tn=Payment";
	 }
}
