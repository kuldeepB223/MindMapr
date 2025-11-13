//package com.mindmapr.auth.config;
//
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//@EnableWebSecurity //these two configuration tells to spring, this SecurityConfig class is configure security rules
//// which means spring has a security -> if any user is not login he should not access any API of our application
//// but we need to give access everyone of register or login API
//public class SecurityConfig {
//
//	public SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception {
//		http.csrf(csrf -> csrf.disable())
//		.authorizeHttpRequests(auth -> auth.requestMatchers("/api/auth/**").permitAll()
//				.anyRequest().authenticated()
//		);
//		
//		return http.build();
//	}
//}
//
//
////           .csrf(csrf -> csrf.disable())  ----------------    Disables CSRF protection (not needed for REST APIs).
//
////           .requestMatchers("/api/auth/**").permitAll()  ------------ Allows `/register` and `/login` without authentication.
//
////           .anyRequest().authenticated()  ----------------   Requires JWT for all other future API


package com.mindmapr.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable()) // Disable CSRF for REST APIs
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll() // allow register and login
                .anyRequest().authenticated() // everything else requires login
            )
            .formLogin(form -> form.disable()) // disable default login form
            .httpBasic(basic -> basic.disable()); // disable HTTP basic authentication

        return http.build();
    }
}
