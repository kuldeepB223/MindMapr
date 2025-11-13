package com.mindmapr.auth.config;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private final String secretKey = "VerySecretKeyThatShouldBeAtleast32CharactersLong";
	
	// 86400000 miliSeconds == 24 hours
	private final long expiration = 86400000; 
	
	//method for Generating token of user email
	//means it creates JWT for user when they log in 
	public String generateToken(String email) {
		return Jwts.builder()
				.setSubject(email)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + expiration))
				.signWith(Keys.hmacShaKeyFor(secretKey.getBytes()))
				.compact();
	}
	
	//method for extract email from token
	//means it reads the email from the token to verify who the user is log in.
	public String extractEmail(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(secretKey.getBytes())
				.build()
				.parseClaimsJws(token)
				.getBody()
				.getSubject();
	}
}
