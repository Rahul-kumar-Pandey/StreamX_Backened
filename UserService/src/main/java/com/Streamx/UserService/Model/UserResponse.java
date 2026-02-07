package com.Streamx.UserService.Model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;

public class UserResponse {
	Long id;
	String email;
	String password;
	String firstName;
	String lastName;
	LocalDateTime createdAT;
	LocalDateTime updatedAt;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public UserResponse() {
		
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public LocalDateTime getCreatedAT() {
		return createdAT;
	}
	public void setCreatedAT(LocalDateTime createdAT) {
		this.createdAT = createdAT;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	public UserResponse(Long id, String email, String password, String firstName, String lastName,
			LocalDateTime createdAT, LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.email = email;
		this.password = password;
		this.firstName = firstName;
		this.lastName = lastName;
		this.createdAT = createdAT;
		this.updatedAt = updatedAt;
	}
}
