package com.example.The.Green.Corner.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.The.Green.Corner.Entity.Equipment;
import com.example.The.Green.Corner.Services.EquipmentService;

@RestController
public class EquipmentController {

	@Autowired
	private EquipmentService equipmentService;
	
	@PostMapping("/equipment")
	public ResponseEntity<Equipment> addEquipment(@RequestBody Equipment equipment){
		return ResponseEntity.status(HttpStatus.CREATED).body(equipmentService.addEquipment(equipment));
	}
	
	@GetMapping("/getallequipments")
	public ResponseEntity<List<Equipment>> getAllEquipment(){
		return ResponseEntity.status(HttpStatus.OK).body(equipmentService.getAllEquip());
	}
	
	@GetMapping("/equipment/{id}")
	public ResponseEntity<Optional<Equipment>> getEquipById(@PathVariable int id){
		return ResponseEntity.status(HttpStatus.OK).body(equipmentService.getEquiById(id));
	}
	
}
