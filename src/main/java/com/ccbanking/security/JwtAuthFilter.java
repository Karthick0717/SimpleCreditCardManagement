package com.ccbanking.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ccbanking.entity.User;
import com.ccbanking.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

	@Autowired
	private JwtUtil jwtUtil;   // to read and validate token
	
	@Autowired
	private UserRepository userRepository; // to check whether user exists in db or not
	
	
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, java.io.IOException {
		
		String authHeader = request.getHeader("Authorization");
		
		String token  = null;
		String email = null;
		
		// checking bearer token
		if (authHeader != null && authHeader.startsWith("Bearer")) {
			
			token = authHeader.substring(7);  // removing bearer
			email = jwtUtil.extractEmail(token); // extracting email
			
		}
		
		// if email exists and not logged in
		if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			
			User user = userRepository.findByEmail(email).orElse(null);
			
			if (user != null && jwtUtil.isValidToken(token)) {
				
				// user is authenticated and no password needed
				UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(user.getEmail(), null, null);
			
			
				authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request)); // stores session and ip address
				
				SecurityContextHolder.getContext().setAuthentication(authToken);  // USer logged in and allowed to use api
			}
			
			
		}
		
		//Continue the request to next filter or controller
         //Without this line, request will stop inside filter only.
		filterChain.doFilter(request, response);
	}
	
	
	
}
