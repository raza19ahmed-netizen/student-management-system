package com.student.management.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginDTO {

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Password is required")
    private String password;

    // 🔹 Default Constructor
    public LoginDTO() {
    }

    // 🔹 Parameterized Constructor
    public LoginDTO(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // 🔹 GETTERS

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    // 🔹 SETTERS

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}