package org.ac.cst8277.guo.hongchen.usermanagement.service;

import org.ac.cst8277.guo.hongchen.usermanagement.dto.CreateUserRequest;
import org.ac.cst8277.guo.hongchen.usermanagement.dto.UserResponse;
import org.ac.cst8277.guo.hongchen.usermanagement.entity.User;
import org.ac.cst8277.guo.hongchen.usermanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    public List<UserResponse> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
            .map(this::convertToUserResponse)
            .collect(Collectors.toList());
    }
    
    public User createUser(CreateUserRequest request) {
        User user = new User();
        
        // Generate UUID and convert to byte array
        String uuid = UUID.randomUUID().toString().replace("-", "");
        user.setId(hexToBytes(uuid));
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setCreated((int)(System.currentTimeMillis() / 1000));
        
        return userRepository.save(user);
    }
    
    private UserResponse convertToUserResponse(User user) {
        String userId = bytesToHex(user.getId());
        return new UserResponse(userId, user.getName(), user.getEmail(), null);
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
    
    private byte[] hexToBytes(String hex) {
        int len = hex.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)
                                 + Character.digit(hex.charAt(i+1), 16));
        }
        return data;
    }
}
