package com.ccbanking.serviceImpl;

import java.time.LocalDateTime;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.ccbanking.dto.LoginRequest;
import com.ccbanking.dto.RegisterRequest;
import com.ccbanking.entity.User;
import com.ccbanking.enums.UserType;
import com.ccbanking.repository.UserRepository;
import com.ccbanking.security.JwtUtil;
import com.ccbanking.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtUtil jwtUtils;
	
	
	@Override
	public String register(RegisterRequest rRequest) {
		
		User user = new User(); 
		
		user.setFullName(rRequest.getFullName());
		user.setEmail(rRequest.getEmail());
		user.setPassword(passwordEncoder.encode(rRequest.getPassword()));  // encoding the password
		user.setUserType(rRequest.getUserType() == null ? UserType.USER : rRequest.getUserType() );
		user.setPhoneNumber(rRequest.getPhoneNumber());
		user.setUserType(rRequest.getUserType());
		user.setCreatedAt(LocalDateTime.now());
		
		userRepository.save(user);
		
		return "User registered successfully";
	}

	@Override
	public String login(LoginRequest lRequest) {
		
		User user = userRepository.findByEmail(lRequest.getEmail())
				                  .orElseThrow(()-> new RuntimeException("User Email could not be found"));
		
		if (!passwordEncoder.matches(lRequest.getPassword(), user.getPassword())) {
			throw new RuntimeException("Wrong Password");
		}
		
		String token = jwtUtils.generateToken(user.getEmail());
		
		return token;
		
		
	}

}
