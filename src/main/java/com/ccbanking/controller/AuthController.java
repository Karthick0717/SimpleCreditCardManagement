package com.ccbanking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ccbanking.dto.LoginRequest;
import com.ccbanking.dto.RegisterRequest;
import com.ccbanking.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private AuthService authService;
	
	@PostMapping("/register")
	public String registerUser(@RequestBody RegisterRequest regRequest) {
		
		return authService.register(regRequest);
		
	}
	
	
	@PostMapping ("/login")
	public String loginUser(@RequestBody LoginRequest logRequest) {
		
		return authService.login(logRequest);
		
	}
	
	
	
}
