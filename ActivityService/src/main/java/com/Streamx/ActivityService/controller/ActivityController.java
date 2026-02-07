package com.Streamx.ActivityService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Streamx.ActivityService.model.ActivityRequest;
import com.Streamx.ActivityService.model.ActivityResponse;
import com.Streamx.ActivityService.services.ActivityService;

@RestController
@RequestMapping("/api/activity")
public class ActivityController {
	@Autowired
	private ActivityService activityService;
	
	@PostMapping
	public ResponseEntity<ActivityResponse> trackActivity(@RequestBody ActivityRequest request){
		return ResponseEntity.ok(activityService.trackActivity(request));
	}
}
