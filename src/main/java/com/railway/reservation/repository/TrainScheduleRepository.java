package com.railway.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.railway.reservation.entities.TrainSchedule;
import com.railway.reservation.entities.TrainScheduleId;

public interface TrainScheduleRepository extends JpaRepository<TrainSchedule, TrainScheduleId> {

}
