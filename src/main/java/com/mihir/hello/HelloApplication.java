package com.mihir.hello;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 1. APPLICATION STARTER
@SpringBootApplication  // Combines @Configuration, @EnableAutoConfiguration, @ComponentScan
public class HelloApplication {

	public static void main(String[] args) {
		SpringApplication.run(HelloApplication.class, args);
	}

}
