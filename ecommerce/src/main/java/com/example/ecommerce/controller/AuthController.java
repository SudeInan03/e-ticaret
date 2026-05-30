package com.example.ecommerce.controller;

import com.example.ecommerce.dto.UserRegisterDto;
import com.example.ecommerce.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody UserRegisterDto dto) {
        return userService.registerUser(dto);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestParam String username, @RequestParam String password) {
        return userService.loginUser(username, password);
    }
}