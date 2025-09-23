package com.patientmanagementsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.patientmanagementsystem.dto.LoginRequest;
import com.patientmanagementsystem.dto.LoginResponse;
import com.patientmanagementsystem.dto.SignupResponse;
import com.patientmanagementsystem.security.AuthService;
import com.patientmanagementsystem.security.CustomUserDetailsService;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")

public class AuthController {
	
	@Autowired
	private AuthService authService;
	
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginRequest loginRequest)
	{
		return ResponseEntity.ok(authService.login(loginRequest));
		
	}
	
	@PostMapping("/signup")
	public ResponseEntity<SignupResponse> signUp(@RequestBody LoginRequest loginRequest)
	{
		return ResponseEntity.ok(authService.signup(loginRequest));
		
	}
	

}
