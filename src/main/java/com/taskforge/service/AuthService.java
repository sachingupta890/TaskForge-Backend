package com.taskforge.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.taskforge.dto.LoginRequest;
import com.taskforge.dto.LoginResponse;
import com.taskforge.dto.RegisterRequest;
import com.taskforge.entity.Role;
import com.taskforge.entity.User;
import com.taskforge.repository.RoleRepository;
import com.taskforge.repository.UserRepository;

@Service
public class AuthService {
    
    RoleRepository roleRepository;
    UserRepository userRepository;
    
    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    public AuthService(
        RoleRepository roleRepository,
        UserRepository userRepository,
        PasswordEncoder passwordEncoder,
        JwtService jwtService
    ) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public void register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("User Already Exists");
        }

        Role userRole = roleRepository.findByName("user")
                .orElseThrow(() -> new RuntimeException("Default Role not found"));

        LocalDateTime now = LocalDateTime.now();

        User user = new User();

        user.setEmail(request.getEmail());

        // Temporary - BCrypt will be added next
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());

        user.setRole(userRole);
        user.setIsActive(true);

        user.setCreatedAt(now);
        user.setUpdatedAt(now);

        userRepository.save(user);
    }
    
    public List<User> usersGet() {

        List<User> users = userRepository.findAll();

        return users;
    }
    

    public LoginResponse login(LoginRequest request) {

    User user = userRepository.findByEmail(
            request.getEmail()
    ).orElseThrow(() ->
            new RuntimeException("Invalid Email or Password")
    );

    boolean passwordMatches =
            passwordEncoder.matches(
                    request.getPassword(),
                    user.getPasswordHash()
            );

    if (!passwordMatches) {
        throw new RuntimeException(
                "Invalid Email or Password"
        );
    }

    String accessToken =
            jwtService.generateAccessToken(
                    user.getId(),
                    user.getEmail(),
                    user.getRole().getName()
            );

    return new LoginResponse(accessToken);
}
}
