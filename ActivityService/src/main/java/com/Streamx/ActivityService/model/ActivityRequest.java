package com.Streamx.ActivityService.model;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Field;

public class ActivityRequest {
	private String userId;
	private ActivityType type;
	private Integer duration;
	private Integer columnBurn;
	private LocalDateTime startTime;
	private Map<String,Object>additionalMatrix;
	public String getUserId() {
		return userId;
	}
	public ActivityRequest() {
		super();
		// TODO Auto-generated constructor stub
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
}
