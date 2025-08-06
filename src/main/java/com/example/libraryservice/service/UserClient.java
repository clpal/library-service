package com.example.libraryservice.service;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.example.libraryservice.model.UserResponse;

import java.util.List;

@Service
public class UserClient {

    private final WebClient webClient;

    public UserClient(WebClient.Builder webClientBuilder) {
        // Replace with the actual base URL of the user service
        this.webClient = webClientBuilder.baseUrl("http://localhost:8081").build();
    }

    public UserResponse getUser(Long userId) {
        return webClient.get()
                .uri("/users/{id}", userId)
                .retrieve()
                .bodyToMono(UserResponse.class)
                .block(); // Blocking for simplicity; consider reactive return types for production
    }

    public List<UserResponse> getAllUsers() {
        return webClient.get()
                .uri("/users/getAllUsers")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<UserResponse>>() {})
                .block(); // Blocking for simplicity; consider reactive return types for production
    }

}
