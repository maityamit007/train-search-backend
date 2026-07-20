package com.trainsearch.tracking;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TrainsearchApplication {

    @Value("${DB_URL:NOT_FOUND}")
    private String dbUrl;

    @PostConstruct
    public void print() {
        System.out.println("DB_URL = " + dbUrl);
    }
	public static void main(String[] args) {
		SpringApplication.run(TrainsearchApplication.class, args);
	}

}
