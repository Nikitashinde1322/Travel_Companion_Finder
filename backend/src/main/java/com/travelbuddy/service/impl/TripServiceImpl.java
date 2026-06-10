package com.travelbuddy.service.impl;

import com.travelbuddy.dto.CreateTripRequestDto;
import com.travelbuddy.dto.TripResponseDto;
import com.travelbuddy.entity.Trip;
import com.travelbuddy.entity.User;
import com.travelbuddy.exception.ResourceNotFoundException;
import com.travelbuddy.repository.JoinRequestRepository;
import com.travelbuddy.repository.TripRepository;
import com.travelbuddy.repository.UserRepository;
import com.travelbuddy.service.TripService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TripServiceImpl implements TripService {

    private final TripRepository tripRepository;
    private final UserRepository userRepository;
    private final JoinRequestRepository joinRequestRepository;

    public TripServiceImpl(
            TripRepository tripRepository,
            UserRepository userRepository,
            JoinRequestRepository joinRequestRepository) {

        this.tripRepository = tripRepository;
        this.userRepository = userRepository;
        this.joinRequestRepository = joinRequestRepository;
    }

    @Override
    public TripResponseDto createTrip(
            String email,
            CreateTripRequestDto request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Trip trip = Trip.builder()
                .destination(request.getDestination())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .budget(request.getBudget())
                .description(request.getDescription())
                .user(user)
                .build();

        Trip savedTrip = tripRepository.save(trip);

        return mapToDto(savedTrip);
    }

    @Override
    public List<TripResponseDto> getMyTrips(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        return tripRepository.findByUser(user)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<TripResponseDto> searchTrips(String destination) {

        return tripRepository
                .findByDestinationContainingIgnoreCase(destination)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    @Transactional
    public void deleteTrip(Long tripId, String email) {

        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Trip not found"));

        if (!trip.getUser().getEmail().equals(email)) {
            throw new RuntimeException(
                    "You can only delete your own trip"
            );
        }

        // Delete all join requests for this trip
        joinRequestRepository.deleteByTrip(trip);

        // Delete trip
        tripRepository.delete(trip);
    }

    private TripResponseDto mapToDto(Trip trip) {

        return TripResponseDto.builder()
                .id(trip.getId())
                .destination(trip.getDestination())
                .startDate(trip.getStartDate())
                .endDate(trip.getEndDate())
                .budget(trip.getBudget())
                .description(trip.getDescription())
                .userId(trip.getUser().getId())
                .userName(trip.getUser().getName())
                .build();
    }
}