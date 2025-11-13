package com.mindmapr.auth.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mindmapr.auth.model.User;
import com.mindmapr.auth.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private AuthService authService;
	
	//New User Registration
	@PostMapping("/register")
	public String userRegistration(@RequestBody User user) {
		return authService.register(user);
	}
	
	//User Login
//	public String userLogin(@RequestBody String email, @RequestBody String Password) { 
//not allowed because spring boot not allow multiple @RequestBody in a single method
	@PostMapping("/login")
	public Map<String, String> userLogin(@RequestBody Map<String, String> credentials) {
		String email = credentials.get("email");
		String password = credentials.get("password");
		String token = authService.login(email, password);
		return Map.of("token", token);
	}
	
}
