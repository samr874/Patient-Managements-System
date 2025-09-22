package com.patientmanagementsystem.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
public class PatientController {
	
	@GetMapping("/home")
	public String getHomepage()
	{
		return "Hello world!";
		
	}

	
}
