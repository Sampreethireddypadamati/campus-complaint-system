package com.campus.complaints;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.campus")
public class CampusComplaintSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(CampusComplaintSystemApplication.class, args);
	}

}
