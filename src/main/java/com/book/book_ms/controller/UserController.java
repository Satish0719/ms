package com.book.book_ms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.book.book_ms.model.User;
import com.book.book_ms.securityConfig.JwtUtil;
import com.book.book_ms.service.UserService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	 @Autowired private AuthenticationManager authManager;
	 @Autowired private JwtUtil jwtUtil;
	
	 @PostMapping("/login")
	    public String login(@RequestBody User user) {
	        authManager.authenticate(
	            new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword())
	        );
	        return jwtUtil.generateToken(user.getEmail());
	    }
	

	@PostMapping("/add")
	public Object addUser(@Valid @RequestBody User user) {
		System.out.println("user "+user);
		return userService.addUser(user);
		
	}

}
