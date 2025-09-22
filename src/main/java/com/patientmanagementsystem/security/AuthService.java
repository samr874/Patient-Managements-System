package com.patientmanagementsystem.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.stereotype.Service;

import com.patientmanagementsystem.dto.LoginRequest;
import com.patientmanagementsystem.dto.LoginResponse;

@Service
public class AuthService {
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	public LoginResponse login(LoginRequest loginRequest)
	{
	
	}

}
