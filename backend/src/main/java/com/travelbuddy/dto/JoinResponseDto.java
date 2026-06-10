package com.travelbuddy.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JoinResponseDto {

    private Long requestId;

    private Long tripId;

    private String senderName;

    private String senderEmail;

    private String status;
}