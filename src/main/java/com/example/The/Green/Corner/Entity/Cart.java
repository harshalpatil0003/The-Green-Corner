package com.example.The.Green.Corner.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class Cart {
	
	@Id
	private int id= 1;
	
	@ManyToMany(cascade = {CascadeType.PERSIST,CascadeType.MERGE})
	private List<Plant> plants;
	
	@ManyToMany(cascade = {CascadeType.PERSIST,CascadeType.MERGE})
	private List<Equipment> equipments;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public List<Plant> getPlants() {
		return plants;
	}

	public void setPlants(List<Plant> plants) {
		this.plants = plants;
	}

	public List<Equipment> getEquipments() {
		return equipments;
	}

	public void setEquipments(List<Equipment> equipments) {
		this.equipments = equipments;
	}
}
