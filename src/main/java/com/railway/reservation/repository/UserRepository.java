package com.railway.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.railway.reservation.entities.User;

public interface UserRepository extends JpaRepository<User, String> {
    // findById already works with username (primary key)
}
