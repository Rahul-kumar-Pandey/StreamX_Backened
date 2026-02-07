package com.Streamx.ActivityService.model;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection="activities")
public class Activity {
	@Id
	private String id;
	private String userId;
	private ActivityType type;
	private Integer duration;
	private Integer columnBurn;
	private LocalDateTime startTime;
	
	@Field("matrices")
	private Map<String,Object>additionalMatrix;
	
	@CreatedDate
	private LocalDateTime createdAt;
	@LastModifiedDate
	private LocalDateTime updatedAt;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public Activity() {
		
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public ActivityType getType() {
		return type;
	}
	public void setType(ActivityType type) {
		this.type = type;
	}
	public Integer getDuration() {
		return duration;
	}
	public void setDuration(Integer duration) {
		this.duration = duration;
	}
	public Integer getColumnBurn() {
		return columnBurn;
	}
	public void setColumnBurn(Integer columnBurn) {
		this.columnBurn = columnBurn;
	}
	public LocalDateTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}
	public Map<String, Object> getAdditionalMatrix() {
		return additionalMatrix;
	}
	public void setAdditionalMatrix(Map<String, Object> additionalMatrix) {
		this.additionalMatrix = additionalMatrix;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	public Activity(String id, String userId, ActivityType type, Integer duration, Integer columnBurn,
			LocalDateTime startTime, Map<String, Object> additionalMatrix, LocalDateTime createdAt,
			LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.userId = userId;
		this.type = type;
		this.duration = duration;
		this.columnBurn = columnBurn;
		this.startTime = startTime;
		this.additionalMatrix = additionalMatrix;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}
}
