package com.Streamx.ActivityService.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {
	@Bean
	public NewTopic activityEventsTopic() {
		return TopicBuilder.name("activity_events").build();//created a new topic
	}
}
