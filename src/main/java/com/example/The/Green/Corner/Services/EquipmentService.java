package com.example.The.Green.Corner.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.The.Green.Corner.Entity.Equipment;
import com.example.The.Green.Corner.Entity.Reviews;
import com.example.The.Green.Corner.Repository.EquipmentRepository;

@Service
public class EquipmentService {

	@Autowired
	private EquipmentRepository equipmentRepository;
	
	public Equipment addEquipment(Equipment equipment) {
		return equipmentRepository.save(equipment);
	}
	
	
	public List<Equipment> getAllEquip(){
		return equipmentRepository.findAll();
	}
	
	public Optional<Equipment> getEquiById(int id){
		return equipmentRepository.findById(id);
	}
	
	
//	public Equipment addEquiptReview(Reviews reviews) {
//		return equipmentRepository.save(reviews);
//	}
	
	
	
	
	
}
