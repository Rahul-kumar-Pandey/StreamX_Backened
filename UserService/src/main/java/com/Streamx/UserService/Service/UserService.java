package com.Streamx.UserService.Service;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.Streamx.UserService.Model.EntityUser;
import com.Streamx.UserService.Model.RegisterRequest;
import com.Streamx.UserService.Model.UserResponse;
import com.Streamx.UserService.Repository.UserRepository;



@Service
public class UserService {
	
	@Autowired 
	UserRepository userRepository;
	public UserResponse register(RegisterRequest request){
		if(userRepository.existsByEmail(request.getEmail())){
			throw new RuntimeException("Email Already Exists");
		}
		EntityUser user=new EntityUser();
		user.setEmail(request.getEmail());
		user.setFirstName(request.getFirstName());
		user.setLastName(request.getLastName());
		user.setPassword(request.getPassword());
		
		
		EntityUser response=userRepository.save(user);
		UserResponse userResponse=new UserResponse();
		userResponse.setEmail(response.getEmail());
		userResponse.setFirstName(response.getFirstName());
		userResponse.setLastName(response.getLastName());
		userResponse.setCreatedAT(response.getCreatedAT());
		userResponse.setUpdatedAt(response.getUpdatedAt());
		
		return userResponse;
	}
	public UserResponse getUserProfile(Long userId) {
		EntityUser response=userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User Not Found"));
		UserResponse userResponse=new UserResponse();
		userResponse.setEmail(response.getEmail());
		userResponse.setFirstName(response.getFirstName());
		userResponse.setLastName(response.getLastName());
		userResponse.setCreatedAT(response.getCreatedAT());
		userResponse.setUpdatedAt(response.getUpdatedAt());
		
		return userResponse;
	}
	public  Boolean existsByUserId(Long userId) {
		// TODO Auto-generated method stub
		return userRepository.existsById(userId);
	}
	
}
