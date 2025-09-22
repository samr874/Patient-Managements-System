package com.patientmanagementsystem.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DoctorsController {
	
	@GetMapping("/doctorsdashboard")
	public String getDashboardDetails()
	{
		return "Doctors dashboard";
		
	}
}
