package com.travelbuddy.dto;

import lombok.Data;

@Data
public class UpdateProfileRequestDto {

    private Integer age;

    private String gender;

    private String bio;

    private String city;

    private String profilePicture;
}