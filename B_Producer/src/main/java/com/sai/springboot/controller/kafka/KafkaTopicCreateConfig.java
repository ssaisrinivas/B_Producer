package com.sai.springboot.controller.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicCreateConfig {

	@Bean
	NewTopic createMyTopic() {
		
		return new NewTopic("order-topic",3,(short)1);
	}
	
}
