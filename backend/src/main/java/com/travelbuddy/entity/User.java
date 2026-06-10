package com.travelbuddy.entity;

import com.travelbuddy.enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    private String mobile;

    private String gender;

    private Integer age;

    private String city;

    @Column(length = 1000)
    private String bio;

    private String profilePicture;

    private Boolean verified = false;

    private Integer trustScore = 0;

    @Enumerated(EnumType.STRING)
    private Role role = Role.USER;
}