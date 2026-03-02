package com.railway.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.railway.reservation.entities.Booking;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

    List<Booking> findByUser_Username(String username);
}
