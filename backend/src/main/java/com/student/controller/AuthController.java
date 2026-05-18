package com.student.controller;

import com.student.entity.User;
import com.student.service.UserService;
import com.student.util.ApiResponse;
import com.student.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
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
            return ApiResponse.created(createdUser, "注册成功");
        } catch (IllegalArgumentException e) {
            return ApiResponse.badRequest(e.getMessage());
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

            Map<String, Object> extra = new HashMap<>();
            extra.put("token", token);
            extra.put("user", user);
            return ApiResponse.okWithExtra(null, "登录成功", extra);
        } catch (IllegalArgumentException e) {
            return ApiResponse.unauthorized(e.getMessage());
        }
    }

    /**
     * 获取当前用户信息
     */
    @GetMapping("/current")
    public ResponseEntity<Map<String, Object>> getCurrentUser(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.replace("Bearer ", "");
            String username = new JwtUtil().extractUsername(token);

            User user = userService.findByUsername(username).orElse(null);
            if (user != null) {
                user.setPassword(null);
            }
            return ApiResponse.ok(user);
        } catch (Exception e) {
            return ApiResponse.unauthorized("获取用户信息失败");
        }
    }
}
