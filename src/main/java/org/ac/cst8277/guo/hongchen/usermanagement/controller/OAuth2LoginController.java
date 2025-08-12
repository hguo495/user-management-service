package org.ac.cst8277.guo.hongchen.usermanagement.controller;

import org.ac.cst8277.guo.hongchen.usermanagement.service.OAuth2AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
public class OAuth2LoginController {

    @Autowired
    private OAuth2AuthService oAuth2AuthService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // 简单的JSON响应，不需要HTML模板
    @GetMapping("/users")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> usersInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("message", "You're looking for Users API!");
        info.put("correct_endpoint", "/api/users");
        info.put("method", "GET");
        info.put("authentication", "Bearer Token required");
        info.put("example", "curl -X GET http://localhost:8080/api/users -H 'Authorization: Bearer YOUR_TOKEN'");
        info.put("get_token", "POST /auth/login with {\"email\":\"angela@merkel.de\",\"password\":\"password\"}");
        return ResponseEntity.ok(info);
    }

    // 简单的JSON响应，不需要HTML模板
    @GetMapping("/roles")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> rolesInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("message", "You're looking for Roles API!");
        info.put("correct_endpoint", "/api/roles");
        info.put("method", "GET");
        info.put("authentication", "Bearer Token required");
        info.put("example", "curl -X GET http://localhost:8080/api/roles -H 'Authorization: Bearer YOUR_TOKEN'");
        info.put("get_token", "POST /auth/login with {\"email\":\"angela@merkel.de\",\"password\":\"password\"}");
        return ResponseEntity.ok(info);
    }

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal OAuth2User principal, Model model) {
        if (principal != null) {
            // Generate token for the authenticated user
            String token = oAuth2AuthService.generateTokenForGitHubUser(principal);

            model.addAttribute("token", token);
            model.addAttribute("name", principal.getAttribute("name"));
            model.addAttribute("login", principal.getAttribute("login"));
            model.addAttribute("email", principal.getAttribute("email"));

            return "dashboard";
        }
        return "redirect:/login";
    }

    @GetMapping("/user")
    @ResponseBody
    public Map<String, Object> user(@AuthenticationPrincipal OAuth2User principal) {
        return principal.getAttributes();
    }
}