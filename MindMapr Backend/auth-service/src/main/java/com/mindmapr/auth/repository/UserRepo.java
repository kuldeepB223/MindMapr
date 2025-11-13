package com.mindmapr.auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mindmapr.auth.model.User;

public interface UserRepo extends JpaRepository<User, Long>{
	//this JpaRepository Gives CRUD (Create, Read, Update, Delete) support for User entity with ID type Long.
	
	Optional<User> findByEmail(String email);
	// this is Custom method to find a user by their email. We’ll use this for login later.
	
}
