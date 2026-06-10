package com.travelbuddy.controller;

import com.travelbuddy.dto.CreateTripRequestDto;
import com.travelbuddy.dto.TripResponseDto;
import com.travelbuddy.service.TripService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    @PostMapping
    public TripResponseDto createTrip(
            @RequestBody CreateTripRequestDto request,
            Authentication authentication) {

        String email = authentication.getName();

        return tripService.createTrip(email, request);
    }

    @GetMapping("/my-trips")
    public List<TripResponseDto> getMyTrips(
            Authentication authentication) {

        String email = authentication.getName();

        return tripService.getMyTrips(email);
    }

    @GetMapping("/search")
    public List<TripResponseDto> searchTrips(
            @RequestParam String destination) {

        return tripService.searchTrips(destination);
    }

    @DeleteMapping("/{tripId}")
    public String deleteTrip(
            @PathVariable Long tripId,
            Authentication authentication) {

        String email = authentication.getName();

        tripService.deleteTrip(tripId, email);

        return "Trip deleted successfully";
    }
}