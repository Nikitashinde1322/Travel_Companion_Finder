package com.travelbuddy.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateTripRequestDto {

    private String destination;

    private LocalDate startDate;

    private LocalDate endDate;

    private Double budget;

    private String description;
}