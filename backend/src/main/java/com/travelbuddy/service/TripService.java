package com.travelbuddy.service;

import com.travelbuddy.dto.CreateTripRequestDto;
import com.travelbuddy.dto.TripResponseDto;

import java.util.List;

public interface TripService {

    TripResponseDto createTrip(
            String email,
            CreateTripRequestDto request
    );

    List<TripResponseDto> getMyTrips(String email);

    List<TripResponseDto> searchTrips(String destination);

    void deleteTrip(Long tripId, String email);
}