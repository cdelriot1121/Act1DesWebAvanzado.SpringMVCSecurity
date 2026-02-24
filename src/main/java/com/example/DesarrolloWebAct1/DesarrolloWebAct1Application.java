package com.example.DesarrolloWebAct1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.DesarrolloWebAct1.repository")
public class DesarrolloWebAct1Application {

	public static void main(String[] args) {
		SpringApplication.run(DesarrolloWebAct1Application.class, args);
	}

}
