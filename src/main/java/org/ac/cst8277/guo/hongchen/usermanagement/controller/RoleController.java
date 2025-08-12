package org.ac.cst8277.guo.hongchen.usermanagement.controller;

import org.ac.cst8277.guo.hongchen.usermanagement.annotation.RequireToken;
import org.ac.cst8277.guo.hongchen.usermanagement.entity.Role;
import org.ac.cst8277.guo.hongchen.usermanagement.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
    
    @Autowired
    private RoleService roleService;
    
    @GetMapping
    @RequireToken
    public ResponseEntity<List<Role>> getAllRoles() {
        List<Role> roles = roleService.getAllRoles();
        return ResponseEntity.ok(roles);
    }
}