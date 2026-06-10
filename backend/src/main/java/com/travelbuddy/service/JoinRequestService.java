package com.travelbuddy.service;

import com.travelbuddy.dto.JoinResponseDto;

import java.util.List;

public interface JoinRequestService {

    JoinResponseDto sendRequest(
            String senderEmail,
            Long tripId
    );

    List<JoinResponseDto> getRequestsForMyTrips(
            String ownerEmail
    );

    JoinResponseDto approveRequest(
            Long requestId
    );

    JoinResponseDto rejectRequest(
            Long requestId
    );
}