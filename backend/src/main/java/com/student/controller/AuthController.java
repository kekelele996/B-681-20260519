package com.student.controller;

import com.student.common.Result;
import com.student.entity.User;
import com.student.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 认证控制器
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    /**
     * 用户注册
     */
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@Validated @RequestBody User user) {
        try {
            User createdUser = userService.register(user);
            createdUser.setPassword(null);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(Result.success(createdUser, "注册成功").toMap());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Result.error(e.getMessage()).toMap());
        }
    }
    
    /**
     * 用户登录
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");
        
        try {
            String token = userService.login(username, password);
            User user = userService.findByUsername(username).orElse(null);
            
            if (user != null) {
                user.setPassword(null);
            }
            
            return ResponseEntity.ok(Result.success()
                .put("token", token)
                .put("user", user)
                .put("message", "登录成功")
                .toMap());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Result.error(e.getMessage()).toMap());
        }
    }
    
    /**
     * 获取当前用户信息
     */
    @GetMapping("/current")
    public ResponseEntity<Map<String, Object>> getCurrentUser(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.replace("Bearer ", "");
            String username = com.student.util.JwtUtil.class.newInstance().extractUsername(token);
            
            User user = userService.findByUsername(username).orElse(null);
            if (user != null) {
                user.setPassword(null);
            }
            
            return ResponseEntity.ok(Result.success(user).toMap());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Result.error("获取用户信息失败").toMap());
        }
    }
}
