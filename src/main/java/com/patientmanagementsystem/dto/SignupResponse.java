package com.patientmanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class SignupResponse {

	private Long id;
	private String userName;
	public SignupResponse(Long id, String userName) {
		super();
		this.id = id;
		this.userName = userName;
	}
	
	
}
