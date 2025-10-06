package com.practice.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.practice.model.Student;
import com.practice.resources.SpringConfigFile;

public class Test {
	
	public static void main(String[] args) {
		
		ApplicationContext container = new AnnotationConfigApplicationContext(SpringConfigFile.class);
		
		Student obj = (Student) container.getBean("obj");
		
		System.out.println(obj);
	}
}
