package com.akshay.caching_learning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
public class CachingLearningApplication {

	public static void main(String[] args) {
		SpringApplication.run(CachingLearningApplication.class, args);
	}

}
