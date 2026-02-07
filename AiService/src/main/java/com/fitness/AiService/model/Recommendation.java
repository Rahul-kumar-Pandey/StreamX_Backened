package com.fitness.AiService.model;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="recommendations")
public class Recommendation {
	@Id
	private String id;
	private String activityId;
	private String userId;
	private String recommendation;
	private List<String>improvements;
	private List<String>suggestions;
	private List<String>safety;
	private ActivityType activityType;
	
	@CreatedDate
	private LocalDateTime createdAt;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getActivityId() {
		return activityId;
	}

	public void setActivityId(String activityId) {
		this.activityId = activityId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getRecommendation() {
		return recommendation;
	}

	public void setRecommendation(String recommendation) {
		this.recommendation = recommendation;
	}

	public List<String> getImprovements() {
		return improvements;
	}

	public void setImprovements(List<String> improvements) {
		this.improvements = improvements;
	}

	public List<String> getSuggestions() {
		return suggestions;
	}

	public void setSuggestions(List<String> suggestions) {
		this.suggestions = suggestions;
	}

	public List<String> getSafety() {
		return safety;
	}

	public void setSafety(List<String> safety) {
		this.safety = safety;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Recommendation() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ActivityType getActivityType() {
		return activityType;
	}

	public void setActivityType(ActivityType activityType) {
		this.activityType = activityType;
	}
}
