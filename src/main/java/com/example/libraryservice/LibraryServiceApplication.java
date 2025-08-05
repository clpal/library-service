package com.example.libraryservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryServiceApplication {
// http://localhost:8082/library/borrow/1
	public static void main(String[] args) {
		SpringApplication.run(LibraryServiceApplication.class, args);
	}

}
