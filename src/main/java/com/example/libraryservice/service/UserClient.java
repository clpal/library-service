package com.example.libraryservice.service;


import com.example.libraryservice.model.UserResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class UserClient {
//GET http://localhost:8082/library/borrow/1
    private final WebClient webClient = WebClient.create("http://localhost:8081");

    public UserResponse getUser(Long userId) {
        return webClient.get()
                .uri("/users/{id}", userId)
                .retrieve()
                .bodyToMono(UserResponse.class)
                .block();
    }
}
