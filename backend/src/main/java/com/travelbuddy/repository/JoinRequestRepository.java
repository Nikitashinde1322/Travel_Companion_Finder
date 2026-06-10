package com.travelbuddy.repository;

import com.travelbuddy.entity.JoinRequest;
import com.travelbuddy.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface JoinRequestRepository
        extends JpaRepository<JoinRequest, Long> {

    List<JoinRequest> findByTrip(Trip trip);

    @Modifying
    @Transactional
    void deleteByTrip(Trip trip);
}