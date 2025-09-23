package com.patientmanagementsystem.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.patientmanagementsystem.dto.LoginRequest;
import com.patientmanagementsystem.dto.LoginResponse;
import com.patientmanagementsystem.dto.SignupResponse;
import com.patientmanagementsystem.entity.User;
import com.patientmanagementsystem.repository.UserRepository;

@Service
public class AuthService {

	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private AuthUtil authUtil;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	

	public LoginResponse login(LoginRequest loginRequest) {

		Authentication authentication = authenticationManager.authenticate(

				new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

		User user = (User) authentication.getPrincipal();
		String token = authUtil.generateAcessToken(user);
		
		
		
		return new LoginResponse(token,user.getId());

	}


	public SignupResponse signup(LoginRequest loginRequest) {
		
		// 1. Check if a user with this username already exists in the database.
	    if (userRepository.findByUsername(loginRequest.getUsername()).isPresent()) {
	        // 2. If they exist, throw an exception to prevent duplicate usernames.
	        throw new IllegalArgumentException("Username is already taken!");
	    }

	    // 3. If the username is available, create a new user instance.
	    User newUser = new User(loginRequest.getUsername(),loginRequest.getPassword());
	    newUser.setUsername(loginRequest.getUsername());
	    
	    // 4. IMPORTANT: Always encode the password before saving it.
	    newUser.setPassword(passwordEncoder.encode(loginRequest.getPassword()));

	    // 5. Save the new user to the database.
	    User savedUser = userRepository.save(newUser);

	    // 6. Return a success response with the new user's ID and username.
	    return new SignupResponse(savedUser.getId(), savedUser.getUsername());
		
		}
}
