package com.Streamx.UserService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Streamx.UserService.Model.RegisterRequest;
import com.Streamx.UserService.Model.UserResponse;
import com.Streamx.UserService.Service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
	@Autowired
	UserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<UserResponse>register(@Valid @RequestBody RegisterRequest request){
		return ResponseEntity.ok(userService.register(request));
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<UserResponse>getUserProfile(@PathVariable Long userId){
		return ResponseEntity.ok(userService.getUserProfile(userId));
	}
	
	@GetMapping("/{userId}/validate")
	public ResponseEntity<Boolean>validateUser(@PathVariable Long userId){
		return ResponseEntity.ok(userService.existsByUserId(userId));
	}
}
