package com.sai.springboot.controller.kafka;

import java.util.Random;
import java.util.function.Supplier;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaStreamsProducer {
	
	@Bean
	Supplier<RiderLocation> sendRiderLocation(){
		Random random = new Random();
		return () -> {
			String riderId = "Rider" + random.nextInt(200);
			String longi = random.nextInt(200)+ "." + random.nextInt(200);
			String lati = random.nextInt(200)+ "." + random.nextInt(200);
			
			RiderLocation location = new RiderLocation(riderId,longi,lati);
		System.out.println("Sending: "+ location.getRiderId());		
		return location;};
				
	}
	
	@Bean
	Supplier<String> sendRiderStatus(){
		Random random = new Random();
		String status = "Location-" + + random.nextInt();
		return  () -> {
			System.out.println("Sending Rider Location: "+ status);
		return status;};
				
	}

}
