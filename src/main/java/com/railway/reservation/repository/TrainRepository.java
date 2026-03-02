package com.railway.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.railway.reservation.entities.Train;

import java.util.List;

public interface TrainRepository extends JpaRepository<Train, String> {

    // Find trains where route contains both source and destination in order
    List<Train> findAll(); // we will filter manually in service for route check
}
