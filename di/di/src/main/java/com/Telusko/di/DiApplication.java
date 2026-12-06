package com.Telusko.di;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DiApplication {

	public static void main(String[] args) {

		SpringApplication.run(DiApplication.class, args);
		System.out.println("hi");
	}

	@GetMapping("/hello")
	public String sayHello() {
		return "helloworld";
	}

}
