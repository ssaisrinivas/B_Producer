package com.sai.springboot.function;

import java.util.function.Function;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FunctionsClass {
	
	@Bean
	Function<String, String> upperCase(){
		
		return value -> value.toUpperCase();
	}

}
