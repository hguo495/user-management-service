package org.ac.cst8277.guo.hongchen.usermanagement.controller;

import org.ac.cst8277.guo.hongchen.usermanagement.annotation.RequireToken;
import org.ac.cst8277.guo.hongchen.usermanagement.dto.CreateUserRequest;
import org.ac.cst8277.guo.hongchen.usermanagement.dto.UserResponse;
import org.ac.cst8277.guo.hongchen.usermanagement.entity.User;
import org.ac.cst8277.guo.hongchen.usermanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    @RequireToken
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
    
    @PostMapping
    @RequireToken
    public ResponseEntity<User> createUser(@RequestBody CreateUserRequest request) {
        User user = userService.createUser(request);
        return ResponseEntity.ok(user);
    }
}