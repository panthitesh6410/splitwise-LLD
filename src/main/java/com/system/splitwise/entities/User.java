package com.system.splitwise.entities;

import lombok.Data;

import java.util.UUID;

@Data
public class User {
    private String userId;
    private String name;
    private String email;
    private String phone;

    public User(String name, String email, String phone) {
        this.userId = UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
}
