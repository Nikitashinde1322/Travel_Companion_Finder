package com.travelbuddy.service.impl;

import com.travelbuddy.dto.AuthResponseDto;
import com.travelbuddy.dto.LoginRequestDto;
import com.travelbuddy.dto.RegisterRequestDto;
import com.travelbuddy.dto.UpdateProfileRequestDto;
import com.travelbuddy.dto.UserProfileDto;
import com.travelbuddy.entity.User;
import com.travelbuddy.exception.ResourceNotFoundException;
import com.travelbuddy.repository.UserRepository;
import com.travelbuddy.security.JwtService;
import com.travelbuddy.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public User registerUser(RegisterRequestDto request) {

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .mobile(request.getMobile())
                .city(request.getCity())
                .build();

        return userRepository.save(user);
    }

    @Override
    public AuthResponseDto loginUser(LoginRequestDto request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        boolean passwordMatches = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );

        if (!passwordMatches) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(
                user.getEmail()
        );

        return new AuthResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                token,
                "Login Successful"
        );
    }

    @Override
    public UserProfileDto getProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        return UserProfileDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .mobile(user.getMobile())
                .age(user.getAge())
                .city(user.getCity())
                .gender(user.getGender())
                .bio(user.getBio())
                .profilePicture(user.getProfilePicture())
                .role(user.getRole().toString())
                .build();
    }

    @Override
    public UserProfileDto updateProfile(
            String email,
            UpdateProfileRequestDto request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        user.setAge(request.getAge());
        user.setCity(request.getCity());
        user.setBio(request.getBio());
        user.setProfilePicture(request.getProfilePicture());

        if (request.getGender() != null) {
            user.setGender(request.getGender());
        }

        User updatedUser = userRepository.save(user);

        return UserProfileDto.builder()
                .id(updatedUser.getId())
                .name(updatedUser.getName())
                .email(updatedUser.getEmail())
                .mobile(updatedUser.getMobile())
                .age(updatedUser.getAge())
                .city(updatedUser.getCity())
                .gender(updatedUser.getGender())
                .bio(updatedUser.getBio())
                .profilePicture(updatedUser.getProfilePicture())
                .role(updatedUser.getRole().toString())
                .build();
    }
}