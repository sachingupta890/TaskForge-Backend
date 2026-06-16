package com.taskforge.controller;

import com.taskforge.dto.RegisterRequest;
import com.taskforge.entity.User;
import com.taskforge.service.AuthService;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request) {
        authService.register(request);

        return "User registered successfully";
    }

    @GetMapping("/getuser")
    public List<User> getUser() {
        List<User> users = authService.usersGet();
        return users;
    }
    
}