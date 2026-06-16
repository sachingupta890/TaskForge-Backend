package com.taskforge.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskforge.entity.Role;
import com.taskforge.repository.RoleRepository;

@RestController
public class RoleController {

    private RoleRepository roleRepository;

    public RoleController(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }
    
    @GetMapping("/api/roles")
    public List<Role> getRoles() {
        return roleRepository.findAll();
    }

}
