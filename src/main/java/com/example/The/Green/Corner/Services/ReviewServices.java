package com.example.The.Green.Corner.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.The.Green.Corner.Entity.Reviews;
import com.example.The.Green.Corner.Repository.ReviewRepository;

@Service
public class ReviewServices {

	@Autowired
	private ReviewRepository repository;
	
	public Reviews addPlantReview(Reviews reviews) {
		return repository.save(reviews);
	}
	
//	public Reviews addEquiptReview(Reviews reviews) {
//		return repository.save(reviews);
//		
//	}
}
