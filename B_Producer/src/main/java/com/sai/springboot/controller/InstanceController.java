package com.sai.springboot.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InstanceController {
	@Value("${server.port}")
	private String port;

	private final String instanceId = java.util.UUID.randomUUID().toString();

	@GetMapping("/instance-info")
	public String getInstanceInfo() {

		System.out.println("Request received at instance running on port: " + port);

		return "Instance served by Port:" + port + ". Instace Id: " + instanceId;
	}
	
	@PostMapping("/instanceId/{id}")
	public String getInstanceId(@PathVariable int id) {

		System.out.println("Request received at instance id : " + id);

		return "Instance served by Port:" + port + ". Instace Id: " + instanceId + " for Request Id :" + id;
	}

}