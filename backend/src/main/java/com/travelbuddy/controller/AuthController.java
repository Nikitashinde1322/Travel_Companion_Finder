package com.travelbuddy.controller;

import com.travelbuddy.dto.AuthResponseDto;
import com.travelbuddy.dto.LoginRequestDto;
import com.travelbuddy.dto.RegisterRequestDto;
import com.travelbuddy.entity.User;
import com.travelbuddy.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequestDto request) {
        return userService.registerUser(request);
    }

    @PostMapping("/login")
    public AuthResponseDto login(@RequestBody LoginRequestDto request) {
        return userService.loginUser(request);
    }
}