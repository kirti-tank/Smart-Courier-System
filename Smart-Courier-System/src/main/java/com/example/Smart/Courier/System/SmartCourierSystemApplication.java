package com.example.Smart.Courier.System;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SmartCourierSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartCourierSystemApplication.class, args);
	}

}
