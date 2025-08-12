package org.ac.cst8277.guo.hongchen.usermanagement.aspect;

import org.ac.cst8277.guo.hongchen.usermanagement.entity.User;
import org.ac.cst8277.guo.hongchen.usermanagement.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import javax.servlet.http.HttpServletRequest;
import java.util.Optional;

@Aspect
@Component
public class TokenValidationAspect {
    
    @Autowired
    private AuthService authService;
    
    @Around("@annotation(org.ac.cst8277.guo.hongchen.usermanagement.annotation.RequireToken)")
    public Object validateToken(ProceedingJoinPoint joinPoint) throws Throwable {
        // 获取当前请求
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
        HttpServletRequest request = attributes.getRequest();
        
        // 获取Authorization header
        String authHeader = request.getHeader("Authorization");
        
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(401).body("Missing or invalid Authorization header");
        }
        
        String token = authHeader.substring(7);
        Optional<User> user = authService.validateToken(token);
        
        if (!user.isPresent()) {
            return ResponseEntity.status(401).body("Invalid or expired token");
        }
        
        // Token验证通过，继续执行原方法
        return joinPoint.proceed();
    }
}