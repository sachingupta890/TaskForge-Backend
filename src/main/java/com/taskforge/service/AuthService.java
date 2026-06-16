package com.taskforge.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import com.taskforge.dto.RegisterRequest;
import com.taskforge.entity.Role;
import com.taskforge.entity.User;
import com.taskforge.repository.RoleRepository;
import com.taskforge.repository.UserRepository;

@Service
public class AuthService {
    
    RoleRepository roleRepository;
    UserRepository userRepository;

    public AuthService(
        RoleRepository roleRepository,
        UserRepository userRepository
    ) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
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
        user.setPasswordHash(request.getPassword());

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
}
