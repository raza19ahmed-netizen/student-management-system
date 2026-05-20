package com.student.management.controller;

import com.student.management.dto.LoginDTO;
import com.student.management.dto.LoginResponse;
import com.student.management.entity.User;
import com.student.management.repository.UserRepository;
import com.student.management.response.ApiResponse;
import com.student.management.security.JwtUtil;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
public ApiResponse<LoginResponse> login(@RequestBody LoginDTO dto) {

    User user = repo.findByUsername(dto.getUsername());

    if (user == null || !user.getPassword().equals(dto.getPassword())) {
        throw new RuntimeException("Invalid credentials");
    }

    String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());
    
    LoginResponse response = new LoginResponse(token, user.getRole().name());
    
    return new ApiResponse<>("success", "Login successful", response);
}
}
