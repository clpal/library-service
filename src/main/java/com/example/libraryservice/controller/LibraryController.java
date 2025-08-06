package com.example.libraryservice.controller;

import com.example.libraryservice.model.UserResponse;
import com.example.libraryservice.service.UserClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/library")
public class LibraryController {

    @Autowired
    private UserClient userClient;

    @GetMapping("/borrow/{userId}")
    public String borrowBook(@PathVariable Long userId) {
        UserResponse user = userClient.getUser(userId);
        return "Book borrowed by: " + user.getName();
    }

    @GetMapping("/users")
    public List<UserResponse> getAllUsers() {
      return userClient.getAllUsers();

    }
}
