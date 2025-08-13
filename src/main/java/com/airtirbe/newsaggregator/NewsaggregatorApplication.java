package com.airtirbe.newsaggregator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NewsaggregatorApplication {

	public static void main(String[] args) {
		SpringApplication.run(NewsaggregatorApplication.class, args);
		System.out.println("server is running on port 9900");
	}

}
