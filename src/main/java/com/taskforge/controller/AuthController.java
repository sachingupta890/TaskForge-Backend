package com.taskforge.controller;

import com.taskforge.dto.LoginRequest;
import com.taskforge.dto.LoginResponse;
import com.taskforge.dto.RegisterRequest;
import com.taskforge.entity.User;
import com.taskforge.service.AuthService;
import com.taskforge.service.JwtService;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService,JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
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

    @PostMapping("/login")
    public LoginResponse login(
        @RequestBody LoginRequest request
    ) {
        return authService.login(request);
    }

    @GetMapping("/validate")
    public String validate(
            @RequestParam String token) {

        boolean valid = jwtService.validateToken(token);

        return valid
                ? "Valid Token"
                : "Invalid Token";
    }
    
}