package com.example.jwtdem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@SpringBootApplication
public class JwtdemApplication {

	public static void main(String[] args) {
		SpringApplication.run(JwtdemApplication.class, args);
	}

}
