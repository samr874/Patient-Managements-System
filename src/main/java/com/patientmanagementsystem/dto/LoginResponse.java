package com.patientmanagementsystem.dto;

import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties.Jwt;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class LoginResponse {
	
	private String jwtToken;
	private Long id;
	
	public LoginResponse(String jwtToken, Long id) {
		super();
		this.jwtToken = jwtToken;
		this.id = id;
	}
	
	

	
}
