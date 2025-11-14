package com.example.The.Green.Corner.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.The.Green.Corner.Entity.Cart;
import com.example.The.Green.Corner.Entity.Plant;

public interface CartRepository extends JpaRepository<Cart, Integer> {

	Plant save(int plantId);



}
