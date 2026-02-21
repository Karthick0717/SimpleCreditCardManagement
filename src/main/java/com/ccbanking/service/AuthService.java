package com.ccbanking.service;

import com.ccbanking.dto.LoginRequest;
import com.ccbanking.dto.RegisterRequest;

public interface AuthService {
	
	String register(RegisterRequest rRequest); 
	
	String login(LoginRequest lRequest);

}
