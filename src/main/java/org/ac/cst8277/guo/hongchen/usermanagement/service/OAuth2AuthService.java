package org.ac.cst8277.guo.hongchen.usermanagement.service;

import org.ac.cst8277.guo.hongchen.usermanagement.entity.User;
import org.ac.cst8277.guo.hongchen.usermanagement.entity.UserToken;
import org.ac.cst8277.guo.hongchen.usermanagement.entity.Role;
import org.ac.cst8277.guo.hongchen.usermanagement.repository.UserRepository;
import org.ac.cst8277.guo.hongchen.usermanagement.repository.UserTokenRepository;
import org.ac.cst8277.guo.hongchen.usermanagement.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
import java.util.Set;
import java.util.HashSet;

@Service
public class OAuth2AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private UserTokenRepository userTokenRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    public String generateTokenForGitHubUser(OAuth2User oauth2User) {
        // Extract user info from GitHub
        String githubId = oauth2User.getAttribute("id").toString();
        String name = oauth2User.getAttribute("name");
        String email = oauth2User.getAttribute("email");
        String login = oauth2User.getAttribute("login");
        
        // Use login as email if email is null (private email)
        if (email == null) {
            email = login + "@github.local";
        }
        
        // Find or create user
        User user = findOrCreateUser(githubId, name, email);
        
        // Generate UUID token
        String token = UUID.randomUUID().toString();
        
        // Save token with 1 hour expiration
        UserToken userToken = new UserToken(
            token,
            user.getId(),
            LocalDateTime.now(),
            LocalDateTime.now().plusHours(1) 
        );
        userTokenRepository.save(userToken);
        
        return token;
    }
    
    private User findOrCreateUser(String githubId, String name, String email) {
        // Try to find existing user by email
        Optional<User> existingUser = userRepository.findByEmail(email);
        
        if (existingUser.isPresent()) {
            return existingUser.get();
        }
        
        // Create new user
        User newUser = new User();
        
        // Generate UUID for user ID
        String uuid = UUID.randomUUID().toString().replace("-", "");
        newUser.setId(hexToBytes(uuid));
        newUser.setName(name != null ? name : "GitHub User");
        newUser.setEmail(email);
        newUser.setPassword("oauth2"); // Not used for OAuth users
        newUser.setCreated((int)(System.currentTimeMillis() / 1000));
        
        // Assign default subscriber role
        Set<Role> roles = new HashSet<>();
        roleRepository.findAll().forEach(role -> {
            if ("SUBSCRIBER".equals(role.getName())) {
                roles.add(role);
            }
        });
        newUser.setRoles(roles);
        
        return userRepository.save(newUser);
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