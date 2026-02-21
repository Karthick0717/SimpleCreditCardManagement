package com.ccbanking.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

	@Autowired
    private final JwtAuthFilter jwtAuthFilter;

    SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

	@Bean
	public BCryptPasswordEncoder passworEncoder() {
		
		return new BCryptPasswordEncoder();
		
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
	{
		http.csrf(csrf -> csrf.disable())
		    .authorizeHttpRequests(auth-> 
		    auth.requestMatchers("/auth/**").permitAll()   // to permit all endpoints
		    .anyRequest().authenticated())// all other APIs need JWT
		    .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
		    
		return http.build();
		
		
	}	
	
}
