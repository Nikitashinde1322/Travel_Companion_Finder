package com.travelbuddy.dto;

import lombok.Data;

@Data
public class RegisterRequestDto {

    private String name;
    private String email;
    private String password;
    private String mobile;
    private String city;
}