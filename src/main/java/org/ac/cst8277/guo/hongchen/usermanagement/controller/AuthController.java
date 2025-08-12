package org.ac.cst8277.guo.hongchen.usermanagement.controller;

import org.ac.cst8277.guo.hongchen.usermanagement.dto.LoginRequest;
import org.ac.cst8277.guo.hongchen.usermanagement.dto.LoginResponse;
import org.ac.cst8277.guo.hongchen.usermanagement.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        Optional<LoginResponse> response = authService.login(loginRequest);
        
        if (response.isPresent()) {
            return ResponseEntity.ok(response.get());
        } else {
            return ResponseEntity.status(401).build();
        }
    }
    
    @GetMapping("/validate/{token}")
    public ResponseEntity<String> validateToken(@PathVariable String token) {
        Optional<org.ac.cst8277.guo.hongchen.usermanagement.entity.User> user = authService.validateToken(token);
        
        if (user.isPresent()) {
            return ResponseEntity.ok("Token is valid");
        } else {
            return ResponseEntity.status(401).body("Token is invalid");
        }
    }
}
