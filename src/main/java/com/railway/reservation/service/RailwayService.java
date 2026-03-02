package com.railway.reservation.service;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.railway.reservation.entities.Booking;
import com.railway.reservation.entities.Train;
import com.railway.reservation.entities.TrainSchedule;
import com.railway.reservation.entities.TrainScheduleId;
import com.railway.reservation.entities.User;
import com.railway.reservation.repository.BookingRepository;
import com.railway.reservation.repository.TrainRepository;
import com.railway.reservation.repository.TrainScheduleRepository;
import com.railway.reservation.repository.UserRepository;

@Service
public class RailwayService {
    private final UserRepository userRepo;
    private final TrainRepository trainRepo;
    private final TrainScheduleRepository scheduleRepo;
    private final BookingRepository bookingRepo;

    public RailwayService(UserRepository userRepo, TrainRepository trainRepo,
            TrainScheduleRepository scheduleRepo, BookingRepository bookingRepo) {
        this.userRepo = userRepo;
        this.trainRepo = trainRepo;
        this.scheduleRepo = scheduleRepo;
        this.bookingRepo = bookingRepo;
    }

    //Sign Up and Login Service:
    public boolean signUp(String username, String password, String fullName, String email) {
        if (userRepo.existsById(username)) { //Function from spring JPA, this Function checks if username already exists or not
            return false;
        }
        userRepo.save(new User(username, password, fullName, email));
        return true;
    }

    public boolean login(String username, String password) {
        Optional<User> userOpt = userRepo.findById(username);
        if (userOpt.isPresent()) {
            User u = userOpt.get();
            return u.getPassword().equals(password);
        }
        return false;
    }

    // Train searching service
    public List<Train> searchTrains(String source, String destination) {
        return trainRepo.findAll().stream()
                .filter(t -> {
                    String[] stations = t.getRoute().split(",");    //creating array split: {Bangalore, Hyderabad, Mumbai} from "Bangalore,Hyderabad,Mumbai"
                    int srcIndex = Arrays.asList(stations).indexOf(source);
                    int destIndex = Arrays.asList(stations).indexOf(destination);
                    return srcIndex >= 0 && destIndex > srcIndex;
                })
                .collect(Collectors.toList());  //Trains which follow the desired route will be shown as a list to the user
    }

    // Booking Service
    @Transactional
    public boolean bookTrain(String username, String trainName, Date travelDate,
            String source, String destination) {

        Optional<User> userOpt = userRepo.findById(username);
        Optional<Train> trainOpt = trainRepo.findById(trainName);

        if (userOpt.isEmpty() || trainOpt.isEmpty()) {
            return false;
        }

        // Composite key for schedule
        TrainScheduleId tsId = new TrainScheduleId();
        tsId.setTrainName(trainName);
        tsId.setTravelDate(travelDate);

        Optional<TrainSchedule> scheduleOpt = scheduleRepo.findById(tsId);
        if (scheduleOpt.isEmpty()) {
            return false; // Failed due to date availability
        }

        TrainSchedule schedule = scheduleOpt.get();

        if (schedule.getAvailableSeats() <= 0) {
            return false; // Failed due to seat availability
        }

        schedule.setAvailableSeats(schedule.getAvailableSeats() - 1);
        scheduleRepo.save(schedule);

        Booking booking = new Booking(new java.sql.Timestamp(System.currentTimeMillis()),0, destination, source, trainOpt.get(), travelDate, userOpt.get());

        bookingRepo.save(booking);
        return true;
    }

    @Transactional
    public boolean cancelBooking(int bookingId, String username) {
        Optional<Booking> bOpt = bookingRepo.findById(bookingId);
        if (bOpt.isEmpty()) {
            return false;
        }

        Booking book = bOpt.get();
        if (!book.getUser().getUsername().equals(username)) {
            return false;
        }

        if ("CONFIRMED".equals(book.getBookingStatus())) {
            TrainScheduleId tsId = new TrainScheduleId();
            tsId.setTrainName(book.getTrain().getTrainName());
            tsId.setTravelDate(book.getTravelDate());
            scheduleRepo.findById(tsId).ifPresent(s -> {
                s.setAvailableSeats(s.getAvailableSeats() + 1);
                scheduleRepo.save(s);
            });
        }

        book.setBookingStatus("CANCELLED");
        bookingRepo.save(book);
        return true;
    }

    public List<Booking> getUserBookings(String username) {
        // If you modify BookingRepository, you can use findByUser_Username
        return bookingRepo.findByUser_Username(username);
    }
}
