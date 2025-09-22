package com.patientmanagementsystem.dto;

import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties.Jwt;

import lombok.Data;

@Data
public class LoginResponse {
	
	private Jwt jwtToken;
	private Long id;
	

	
}
