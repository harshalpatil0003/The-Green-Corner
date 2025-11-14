package com.example.The.Green.Corner.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import com.example.The.Green.Corner.Repository.PlantRepository;
import com.example.The.Green.Corner.Services.ReviewServices;

@RestController
public class ReviewController {

	@Autowired
	private ReviewServices reviewServices;
	
	@Autowired
	private PlantRepository plantRepository;
	
//	@PostMapping("/plant/{plantid}/review")
//	public ResponseEntity<Reviews> addPlantReviews(@RequestBody Reviews reviews, @PathVariable int plantid){
//		Optional<Plant> plant=plantRepository.findById(plantid);
//		if (plant.isPresent()) {
//			return ResponseEntity.status(HttpStatus.CREATED).body(reviewServices.addPlantReview(reviews));
//		}
//		return null;
//	}
}
