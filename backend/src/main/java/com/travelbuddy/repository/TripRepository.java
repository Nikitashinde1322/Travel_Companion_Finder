package com.travelbuddy.repository;

import com.travelbuddy.entity.Trip;
import com.travelbuddy.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {

    List<Trip> findByUser(User user);

    List<Trip> findByDestinationContainingIgnoreCase(
            String destination
    );
}