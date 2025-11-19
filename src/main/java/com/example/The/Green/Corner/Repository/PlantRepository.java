package com.example.The.Green.Corner.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.The.Green.Corner.Entity.Plant;

public interface PlantRepository extends JpaRepository<Plant, Integer>{
	
	@Query("select p from Plant p where p.rating >=:low and p.rating <=:high")
	public List<Plant> findByRating (double low,double high);
	
	@Query("select p from Plant p where p.rating =:rating")
	public List<Plant> findByRating5 (double rating);
}
