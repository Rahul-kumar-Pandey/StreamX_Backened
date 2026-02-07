package com.fitness.AiService.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fitness.AiService.Repository.RecommendationRepository;
import com.fitness.AiService.model.Recommendation;

@Service
public class RecomenService {
	@Autowired
	private RecommendationRepository recommendationRepository;
	
	public List<Recommendation> getuserReccomendation(String userId) {
		return recommendationRepository.findByUserId(userId);
	}
	
	public Recommendation getActivityRecomendation(String activityId) {
		return recommendationRepository.findByActivityId(activityId).orElseThrow(()->new RuntimeException("No recommendation found for this activity "+activityId));
	}
}
