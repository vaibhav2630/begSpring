package com.LEARNSPRING.FirstApp1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FirstApp1Application {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(FirstApp1Application.class, args);
		
		alien a=context.getBean(alien.class);
		a.say();

		System.out.println("hello");
	}

}
