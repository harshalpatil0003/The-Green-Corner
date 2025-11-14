package com.example.The.Green.Corner.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.The.Green.Corner.Entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{

}
