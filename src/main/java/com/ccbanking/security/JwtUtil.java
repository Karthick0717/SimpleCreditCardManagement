package com.ccbanking.security;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	// secret key used to sign the token
	private final Key SECRET_KEY = Keys.hmacShaKeyFor("mysecretkeymysecretkeymysecretkey12345".getBytes());

	// generating the token
	public String generateToken(String email) {
		
		
		return Jwts.builder()
				   .setSubject(email)
				   .setIssuedAt(new Date())
				   .setExpiration(new Date (System.currentTimeMillis() + 1000 * 60 * 60 * 365))
				   .signWith(SECRET_KEY,io.jsonwebtoken.SignatureAlgorithm.HS256)
				   .compact();
		
		
	}
	
	//It reads and verifies the JWT token and extracts data stored inside it.
	private Claims getClaims(String token) {
		
		return Jwts.parserBuilder()
				    .setSigningKey(SECRET_KEY)  // verify token using secret
				    .build()
				    .parseClaimsJws(token) // open token
				    .getBody();            // get data inside
		
	}
	
	// to know which user is using token
	public String extractEmail(String token) {
		
		return getClaims(token).getSubject();
		
	}
	
	//validate token (expired)
	public boolean isValidToken (String token) {
		
		try {
			getClaims(token);
			return true;
			
		}
		catch (Exception e) {
			return false;
		}
		
		
	}
	
}

