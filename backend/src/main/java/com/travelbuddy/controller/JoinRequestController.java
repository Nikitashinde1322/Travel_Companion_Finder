package com.travelbuddy.controller;

import com.travelbuddy.dto.JoinResponseDto;
import com.travelbuddy.service.JoinRequestService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/join-requests")
public class JoinRequestController {

    private final JoinRequestService joinRequestService;

    public JoinRequestController(
            JoinRequestService joinRequestService
    ) {
        this.joinRequestService = joinRequestService;
    }

    @PostMapping("/{tripId}")
    public JoinResponseDto sendRequest(
            @PathVariable Long tripId,
            Authentication authentication
    ) {

        return joinRequestService.sendRequest(
                authentication.getName(),
                tripId
        );
    }

    @GetMapping
    public List<JoinResponseDto> getRequests(
            Authentication authentication
    ) {

        return joinRequestService.getRequestsForMyTrips(
                authentication.getName()
        );
    }

    @PutMapping("/{requestId}/approve")
    public JoinResponseDto approveRequest(
            @PathVariable Long requestId
    ) {

        return joinRequestService.approveRequest(
                requestId
        );
    }

    @PutMapping("/{requestId}/reject")
    public JoinResponseDto rejectRequest(
            @PathVariable Long requestId
    ) {

        return joinRequestService.rejectRequest(
                requestId
        );
    }
}