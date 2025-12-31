package com.example.source;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.function.Supplier;

@SpringBootApplication
public class SourceApplication {

	@Bean
	public Supplier<String> source() {
		return () -> "Hello " + System.currentTimeMillis();
	}

	public static void main(String[] args) {
		SpringApplication.run(SourceApplication.class, args);
	}
}
