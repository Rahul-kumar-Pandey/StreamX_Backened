package com.fitness.AiService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fitness.AiService.model.Recommendation;
import com.fitness.AiService.services.RecomenService;

@RestController
@RequestMapping("/api/recommendations")
public class RecomenController {
	
	@Autowired
	private RecomenService recomenService;
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<Recommendation>>getuserReccomendation(@PathVariable String userId){
		return ResponseEntity.ok(recomenService.getuserReccomendation(userId));
	}
	
	@GetMapping("/activity/{activityId}")
	public ResponseEntity<Recommendation>getActivityRecomendation(@PathVariable String activityId){
		return ResponseEntity.ok(recomenService.getActivityRecomendation(activityId));
	}
}
