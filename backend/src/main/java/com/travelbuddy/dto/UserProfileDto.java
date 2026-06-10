package com.travelbuddy.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileDto {

    private Long id;

    private String name;

    private String email;

    private String mobile;

    private Integer age;

    private String city;

    private String gender;

    private String bio;

    private String profilePicture;

    private String role;
}