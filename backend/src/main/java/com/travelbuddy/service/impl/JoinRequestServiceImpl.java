package com.travelbuddy.service.impl;

import com.travelbuddy.dto.JoinResponseDto;
import com.travelbuddy.entity.JoinRequest;
import com.travelbuddy.entity.Trip;
import com.travelbuddy.entity.User;
import com.travelbuddy.enums.VerificationStatus;
import com.travelbuddy.exception.ResourceNotFoundException;
import com.travelbuddy.repository.JoinRequestRepository;
import com.travelbuddy.repository.TripRepository;
import com.travelbuddy.repository.UserRepository;
import com.travelbuddy.service.JoinRequestService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JoinRequestServiceImpl
        implements JoinRequestService {

    private final JoinRequestRepository joinRequestRepository;
    private final UserRepository userRepository;
    private final TripRepository tripRepository;

    public JoinRequestServiceImpl(
            JoinRequestRepository joinRequestRepository,
            UserRepository userRepository,
            TripRepository tripRepository
    ) {
        this.joinRequestRepository = joinRequestRepository;
        this.userRepository = userRepository;
        this.tripRepository = tripRepository;
    }

    @Override
    public JoinResponseDto sendRequest(
            String senderEmail,
            Long tripId
    ) {

        User sender = userRepository.findByEmail(senderEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Trip not found"));

        JoinRequest request = JoinRequest.builder()
                .trip(trip)
                .sender(sender)
                .status(VerificationStatus.PENDING)
                .build();

        request = joinRequestRepository.save(request);

        return mapToDto(request);
    }

    @Override
    public List<JoinResponseDto> getRequestsForMyTrips(
            String ownerEmail
    ) {

        User owner = userRepository.findByEmail(ownerEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        List<Trip> trips = tripRepository.findByUser(owner);

        List<JoinResponseDto> responses = new ArrayList<>();

        for (Trip trip : trips) {

            List<JoinRequest> requests =
                    joinRequestRepository.findByTrip(trip);

            for (JoinRequest request : requests) {
                responses.add(mapToDto(request));
            }
        }

        return responses;
    }

    @Override
    public JoinResponseDto approveRequest(
            Long requestId
    ) {

        JoinRequest request =
                joinRequestRepository.findById(requestId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Request not found"));

        request.setStatus(
                VerificationStatus.APPROVED
        );

        joinRequestRepository.save(request);

        return mapToDto(request);
    }

    @Override
    public JoinResponseDto rejectRequest(
            Long requestId
    ) {

        JoinRequest request =
                joinRequestRepository.findById(requestId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Request not found"));

        request.setStatus(
                VerificationStatus.REJECTED
        );

        joinRequestRepository.save(request);

        return mapToDto(request);
    }

    private JoinResponseDto mapToDto(
            JoinRequest request
    ) {

        return JoinResponseDto.builder()
                .requestId(request.getId())
                .tripId(request.getTrip().getId())
                .senderName(request.getSender().getName())
                .senderEmail(request.getSender().getEmail())
                .status(request.getStatus().name())
                .build();
    }
}