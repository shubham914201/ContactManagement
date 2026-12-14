package com.rc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MyApplication1Application {

	public static void main(String[] args) {
		ApplicationContext context= SpringApplication.run(MyApplication1Application.class, args);
		
		Student s=context.getBean(Student.class);
		s.study();
	}

}
