package com.Streamx.ActivityService.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
public class UserValidationService {
	@Autowired
	private WebClient userServiceWebClient;
	
	public Boolean validateUser(String userId) {
		try {
			return userServiceWebClient.get()
					.uri("/api/users/{userId}/validate",Long.valueOf(userId))
					.retrieve()
					.bodyToMono(Boolean.class)
					.block();
		}
		catch(WebClientResponseException ex) {
			ex.printStackTrace();
		}
		return false;
	}
}
