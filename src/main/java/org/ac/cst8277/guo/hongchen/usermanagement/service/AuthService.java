package org.ac.cst8277.guo.hongchen.usermanagement.service;

import org.ac.cst8277.guo.hongchen.usermanagement.dto.LoginRequest;
import org.ac.cst8277.guo.hongchen.usermanagement.dto.LoginResponse;
import org.ac.cst8277.guo.hongchen.usermanagement.entity.User;
import org.ac.cst8277.guo.hongchen.usermanagement.entity.UserToken;
import org.ac.cst8277.guo.hongchen.usermanagement.entity.Role;
import org.ac.cst8277.guo.hongchen.usermanagement.repository.UserRepository;
import org.ac.cst8277.guo.hongchen.usermanagement.repository.UserTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private UserTokenRepository userTokenRepository;
    
    public Optional<LoginResponse> login(LoginRequest loginRequest) {
        Optional<User> userOpt = userRepository.findByEmailAndPassword(
            loginRequest.getEmail(), 
            loginRequest.getPassword()
        );
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            
            // Generate UUID token
            String token = UUID.randomUUID().toString();
            
            // Save token
            UserToken userToken = new UserToken(
                token, 
                user.getId(), 
                LocalDateTime.now(), 
                LocalDateTime.now().plusHours(24)
            );
            userTokenRepository.save(userToken);
            
            // Get user roles
            Set<String> roles = user.getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.toSet());
            
            // Convert byte[] ID to hex string
            String userId = bytesToHex(user.getId());
            
            LoginResponse response = new LoginResponse(
                token, 
                userId, 
                user.getName(), 
                user.getEmail(), 
                roles
            );
            
            return Optional.of(response);
        }
        
        return Optional.empty();
    }
    
    public Optional<User> validateToken(String token) {
        Optional<UserToken> tokenOpt = userTokenRepository.findByToken(token);
        
        if (tokenOpt.isPresent()) {
            UserToken userToken = tokenOpt.get();
            
            if (userToken.getExpiresAt().isAfter(LocalDateTime.now())) {
                return userRepository.findById(userToken.getUserId());
            }
        }
        
        return Optional.empty();
    }
    
    private String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString().toUpperCase();
    }
}
