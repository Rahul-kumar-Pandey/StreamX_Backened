package com.fitness.AiService.services;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class GeminiService {
	
	private final WebClient webClientAi;
	
	@Value("${gemini.api.url}")
	private String geminiApiUrl;
	
	@Value("${gemini.api.key}")
	private String geminiApiKey;
	
	public GeminiService(WebClient webClient) {
		this.webClientAi=webClient;
	}
	public String getRecommendations(String details) {
		Map<String,Object>requestBody=Map.of(
				"contents",new Object[] {
						Map.of("parts",new Object[] {
								Map.of("text",details)
						})
				}
		);
		
		String response=webClientAi.post().uri(geminiApiUrl).header("Content-Type", "application/json").header("x-goog-api-key", geminiApiKey)
		.bodyValue(requestBody).retrieve().bodyToMono(String.class).block();
		
		return response;
	}
}
