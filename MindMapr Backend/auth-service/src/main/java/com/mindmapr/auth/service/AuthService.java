package com.mindmapr.auth.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.mindmapr.auth.config.JwtUtil;
import com.mindmapr.auth.model.User;
import com.mindmapr.auth.repository.UserRepo;

@Service
public class AuthService {

	@Autowired
	private UserRepo userRepository;
		
	@Autowired
	private JwtUtil jwtUtil;
	
	private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	
	//New User Registration
	public String register(User user) {
		//check email is already exist or not in DB
		 if (userRepository.findByEmail(user.getEmail()).isPresent()) {
	            return "User already exists with email: " + user.getEmail();
	        }
		//for encrypt password before saving it in DB
		user.setPassword(encoder.encode(user.getPassword()));
		userRepository.save(user);
		
		return "Registration Successfull !!! ";
	}
	
	
	//User Login
	public String login(String email, String password) {
//		Optional<User> userOpt = userRepository.findByEmail(email);	
//		if(userOpt.isPresent() && encoder.matches(Password, userOpt.get().getPassword())) {
//			return jwtUtil.generateToken(email);
//		}
//		return "Login Successfull !!! ";
		
		User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        if (!encoder.matches(password, user.getPassword())) { //first decrypt password and then check 
            return "Invalid password!";
        }

        // Generate JWT Token
        String token = jwtUtil.generateToken(email);
        return "Login Successfull !!! "+token;
	}
	
}
