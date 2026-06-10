package com.travelbuddy.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class TripResponseDto {

    private Long id;

    private String destination;

    private LocalDate startDate;

    private LocalDate endDate;

    private Double budget;

    private String description;

    private Long userId;

    private String userName;
}