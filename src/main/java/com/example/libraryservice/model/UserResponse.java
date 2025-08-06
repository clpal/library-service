package com.example.libraryservice.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;


public class UserResponse {
    @JsonProperty("id")
    private  Long id;

    @JsonProperty("phone")
    private String phone;


    @JsonProperty("name")
    private String name;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
