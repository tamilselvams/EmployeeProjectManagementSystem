package com.employee.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class EmployeeProjectManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeProjectManagementSystemApplication.class, args);
	}

}
