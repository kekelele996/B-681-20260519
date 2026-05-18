package com.student.controller;

import com.student.common.ApiResponse;
import com.student.common.BusinessException;
import com.student.entity.User;
import com.student.service.UserService;
import com.student.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<User>> register(@Validated @RequestBody User user) {
        User createdUser = userService.register(user);
        createdUser.setPassword(null);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(createdUser, "注册成功"));
    }
    
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Void>> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");
        
        String token = userService.login(username, password);
        User user = userService.findByUsername(username).orElse(null);
        if (user != null) {
            user.setPassword(null);
        }
        
        return ResponseEntity.ok(ApiResponse.successWithToken(token, user, "登录成功"));
    }
    
    @GetMapping("/current")
    public ResponseEntity<ApiResponse<User>> getCurrentUser(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.replace("Bearer ", "");
            String username = JwtUtil.class.newInstance().extractUsername(token);
            
            User user = userService.findByUsername(username).orElse(null);
            if (user != null) {
                user.setPassword(null);
            }
            return ResponseEntity.ok(ApiResponse.success(user));
        } catch (Exception e) {
            throw new BusinessException("获取用户信息失败", HttpStatus.UNAUTHORIZED);
        }
    }
}
