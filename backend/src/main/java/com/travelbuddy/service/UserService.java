package com.travelbuddy.service;

import com.travelbuddy.dto.AuthResponseDto;
import com.travelbuddy.dto.LoginRequestDto;
import com.travelbuddy.dto.RegisterRequestDto;
import com.travelbuddy.dto.UpdateProfileRequestDto;
import com.travelbuddy.dto.UserProfileDto;
import com.travelbuddy.entity.User;

public interface UserService {

    User registerUser(RegisterRequestDto request);

    AuthResponseDto loginUser(LoginRequestDto request);

    UserProfileDto getProfile(String email);

    UserProfileDto updateProfile(
            String email,
            UpdateProfileRequestDto request
    );
}