package com.practice.security.controller;

import com.practice.security.entity.Role;
import com.practice.security.service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/roles")
public class RoleController {
    private RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public ResponseEntity<String> addRole(@RequestBody Role role) {
        roleService.addRole(role);
        return ResponseEntity.ok("DONE");
    }
}
