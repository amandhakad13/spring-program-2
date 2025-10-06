package com.practice.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.practice.model.Student;

@Configuration
public class SpringConfigFile {
	
	@Bean
	public Student obj() {
		
		Student std = new Student();
		std.setId(101);
		std.setName("Aman Dhakad");
		std.setAge(21);
		std.setCity("Indore");
		
		return std;
	}
}
