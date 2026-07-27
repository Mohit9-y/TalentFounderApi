package com.example.talent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication
public class TalentApplication {

	public static void main(String[] args) {

		SpringApplication.run(TalentApplication.class, args);
		System.out.println("Hello World");
	}

}
