package com.Streamx.ActivityService.services;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.Streamx.ActivityService.model.Activity;
import com.Streamx.ActivityService.model.ActivityRequest;
import com.Streamx.ActivityService.model.ActivityResponse;
import com.Streamx.ActivityService.repository.ActivityRepository;

@Service
public class ActivityService {
	@Autowired
	private ActivityRepository activityRepository;
	
	@Autowired
	private UserValidationService userValidationService;
	
	@Autowired
	private KafkaTemplate<String,Activity>kafkaTemplate;
	//method to save activity
	public ActivityResponse trackActivity(ActivityRequest request) {
		if(!userValidationService.validateUser(request.getUserId())) {
			throw new RuntimeException("Invalid User "+request.getUserId());
		}
		
		Activity activity=new Activity();
		activity.setUserId(request.getUserId());
		activity.setType(request.getType());
		activity.setAdditionalMatrix(request.getAdditionalMatrix());
		activity.setColumnBurn(request.getColumnBurn());
		activity.setDuration(request.getDuration());
		activity.setStartTime(request.getStartTime());
		Activity savedActivity=activityRepository.save(activity);
		
		try {
			kafkaTemplate.send("activity_events",savedActivity.getUserId(),savedActivity);
		}catch(Exception Ex) {
			Ex.printStackTrace();
		}
		
		return mapToResponse(savedActivity);
	}

	private ActivityResponse mapToResponse(Activity savedActivity) {
		ActivityResponse response=new ActivityResponse();
		response.setId(savedActivity.getId());
		response.setAdditionalMatrix(savedActivity.getAdditionalMatrix());
		response.setColumnBurn(savedActivity.getColumnBurn());
		response.setCreatedAt(savedActivity.getCreatedAt());
		response.setDuration(savedActivity.getDuration());
		response.setStartTime(savedActivity.getStartTime());
		response.setUpdatedAt(savedActivity.getUpdatedAt());
		response.setUserId(savedActivity.getUserId());
		response.setType(savedActivity.getType());
		return response;
	}

}
