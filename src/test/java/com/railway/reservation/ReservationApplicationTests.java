//package com.railway.reservation;
//
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//import java.util.Arrays;
//import java.util.Calendar;
//import java.util.Date;
//import java.util.GregorianCalendar;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertFalse;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import com.railway.reservation.entities.Booking;
//import com.railway.reservation.entities.Train;
//import com.railway.reservation.entities.TrainSchedule;
//import com.railway.reservation.entities.User;
//import com.railway.reservation.repository.BookingRepository;
//import com.railway.reservation.repository.TrainRepository;
//import com.railway.reservation.repository.TrainScheduleRepository;
//import com.railway.reservation.repository.UserRepository;
//import com.railway.reservation.service.RailwayService;
//
//@SpringBootTest
//class ReservationApplicationTests {
//
//    @Autowired
//    private RailwayService rs;
//
//    @Autowired
//    TrainRepository trainRepo;
//
//    @Autowired
//    TrainScheduleRepository trainScheduleRepo;
//
//    @Test
//    void contextLoads() {
//        System.out.println("context loaded successfully!");
//    }
//
//    @Test
//    void addInventory() throws ParseException {
////			Train train1 = new Train("Bangalore Chennai Express", "Bangalore", "Chennai", "", 70, 500.00);
////            Train train2 = new Train("Chennai Bangalore Express", "Chennai", "Bangalore", "", 70, 500.00);
////            Train train3 = new Train("Bangalore Mumbai Express", "Bangalore", "Chennai", "Hyderabad", 70, 1200.00);
////            trainRepo.save(train1);
////            trainRepo.save(train2);
////            trainRepo.save(train3);
//
//        List<Train> trains = Arrays.asList(
//                new Train("Bangalore Chennai Express", "Bangalore", "Chennai", "Bangalore,Chennai", 500.00),
//                new Train("Chennai Bangalore Express", "Chennai", "Bangalore", "Chennai,Bangalore", 500.00),
//                new Train("Bangalore Mumbai Express", "Bangalore", "Mumbai", "Bangalore,Hyderabad,Mumbai", 1200.00),
//                new Train("Mumbai Bangalore Express", "Mumbai", "Bngalore", "Mumbai,Hyderabad,Bangalore", 1200.00),
//                new Train("Mumbai Delhi Express", "Mumbai", "Delhi", "Mumbai,Surat,Delhi", 1800.00),
//                new Train("Delhi Mumbai Express", "Delhi", "Mumbai", "Delhi,Surat,Mumbai", 1800.00),
//                new Train("Delhi Kolkata Express", "Delhi", "Kolkata", "Delhi,Varanasi,Kolkata", 1500.00),
//                new Train("Kolkata Delhi Express", "Kolkata", "Delhi", "Kolkata,Varanasi,Delhi", 1500.00),
//                new Train("Hyderabad Bangalore Express", "Hyderabad", "Bangalore", "Hyderabad,Anantapur,Bangalore", 900.00),
//                new Train("Bangalore Hyderabad Express", "Bangalore", "Hyderabad", "Bangalore,Anantapur,Hyderabad", 900.00)
//        );
//        trainRepo.saveAll(trains);
//
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//
//        List<TrainSchedule> schedules = Arrays.asList(
//                new TrainSchedule(trains.get(0).getTrainName(), sdf.parse("2025-10-01"), trains.get(0).getTotalSeats(), trains.get(0)),
//                new TrainSchedule(trains.get(1).getTrainName(), sdf.parse("2025-10-02"), trains.get(1).getTotalSeats(), trains.get(1)),
//                new TrainSchedule(trains.get(2).getTrainName(), sdf.parse("2025-10-03"), trains.get(2).getTotalSeats(), trains.get(2)),
//                new TrainSchedule(trains.get(3).getTrainName(), sdf.parse("2025-10-04"), trains.get(3).getTotalSeats(), trains.get(3)),
//                new TrainSchedule(trains.get(4).getTrainName(), sdf.parse("2025-10-05"), trains.get(4).getTotalSeats(), trains.get(4)),
//                new TrainSchedule(trains.get(5).getTrainName(), sdf.parse("2025-10-06"), trains.get(5).getTotalSeats(), trains.get(5)),
//                new TrainSchedule(trains.get(6).getTrainName(), sdf.parse("2025-10-07"), trains.get(6).getTotalSeats(), trains.get(6)),
//                new TrainSchedule(trains.get(7).getTrainName(), sdf.parse("2025-10-08"), trains.get(7).getTotalSeats(), trains.get(7)),
//                new TrainSchedule(trains.get(8).getTrainName(), sdf.parse("2025-10-09"), trains.get(8).getTotalSeats(), trains.get(8)),
//                new TrainSchedule(trains.get(9).getTrainName(), sdf.parse("2025-10-10"), trains.get(9).getTotalSeats(), trains.get(9))
//        );
//        trainScheduleRepo.saveAll(schedules);
//    }
//
//    @Test
//    void testUserSignUp() {
//        boolean result = rs.signUp("harsh", "harsh", "Harshvardhan", "harsh@mail.com");
//        System.out.println("Sign-up result: " + result);
//        assertTrue(result);
//    }
//
////    @Test
////    void testDuplicateSignUp() {
////        rs.signUp("harsh", "harsh", "Harshvardhan", "harsh@mail.com");
////        boolean result = rs.signUp("user1", "pass1", "User One", "user1@mail.com");
////        assertFalse(result);
////    }
//    @Test
//    void testLogin() {
//        boolean log = rs.login("harsh", "harsh");
//        System.out.println(log ? "Login Completed" : "Login failed");
//    }
//
//    @Test
//    void testDuplicateSignUp() {
//        // first sign-up should succeed
//        boolean first = rs.signUp("harshvar", "harsh", "Harshvardhan", "harsh@mail.com");
//        System.out.println("First sign-up: " + first);
//        assertTrue(first);
//
//        // second sign-up with same username should fail
//        boolean second = rs.signUp("harshvar", "pass123", "Another Harsh", "other@mail.com");
//        System.out.println("Second sign-up (duplicate): " + second);
//        assertFalse(second);
//    }
//
//	@Autowired
//    private RailwayService service;
//
//    @Autowired
//    private UserRepository userRepo;
//
//    @Autowired
//    private TrainScheduleRepository scheduleRepo;
//
//    @Autowired
//    private BookingRepository bookingRepo;
//
//    private User testUser;
//    private Train testTrain;
//    private Date travelDate;
//
//    @BeforeEach
//    void setup() {
//        bookingRepo.deleteAll();
//        scheduleRepo.deleteAll();
//        trainRepo.deleteAll();
//        userRepo.deleteAll();
//
//        // create user
//        testUser = new User("john", "pass123", "John Doe", "john@example.com");
//        userRepo.save(testUser);
//
//        // create train
//        testTrain = new Train("Bangalore Mumbai Express", "Bangalore", "Mumbai", "Hyderabad",  500);
//        trainRepo.save(testTrain);
//
//        // create schedule for train
//        travelDate = new GregorianCalendar(2025, Calendar.OCTOBER, 20).getTime();
//        TrainSchedule schedule = new TrainSchedule(testTrain.getTrainName(), travelDate, 70, testTrain);
//        scheduleRepo.save(schedule);
//    }
//
//    @Test
//    void testSearchTrains_shouldReturnMatchingTrains() {
//        List<Train> result = service.searchTrains("Bangalore", "Mumbai");
//        assertEquals(1, result.size());
//        assertEquals("Bangalore Mumbai Express", result.get(0).getTrainName());
//    }
//
//    @Test
//    void testSearchTrains_shouldReturnEmptyForInvalidRoute() {
//        List<Train> result = service.searchTrains("Chennai", "Bangalore");
//        assertTrue(result.isEmpty());
//    }
//
//    @Test
//    void testBookTrain_shouldBookSuccessfully() {
//        boolean booked = service.bookTrain("john", testTrain.getTrainName(), travelDate, "Bangalore", "Chennai");
//        assertTrue(booked);
//
//        // Verify booking stored
//        List<Booking> bookings = bookingRepo.findAll();
//        assertEquals(1, bookings.size());
//        assertEquals("CONFIRMED", bookings.get(0).getBookingStatus());
//    }
//
//    @Test
//    void testBookTrain_shouldFailIfTrainNotFound() {
//        boolean booked = service.bookTrain("john", "InvalidTrain", travelDate, "A", "B");
//        assertFalse(booked);
//    }
//
//    @Test
//    void testBookTrain_shouldFailIfUserNotFound() {
//        boolean booked = service.bookTrain("ghost", testTrain.getTrainName(), travelDate, "A", "B");
//        assertFalse(booked);
//    }
//
//    // cancelBooking()
//    @Test
//    void testCancelBooking_shouldCancelAndIncreaseSeats() {
//        service.bookTrain("john", testTrain.getTrainName(), travelDate, "Bangalore", "Chennai");
//        Booking booking = bookingRepo.findAll().get(0);
//
//        boolean cancelled = service.cancelBooking(booking.getBookingId(), "john");
//        assertTrue(cancelled);
//
//        Booking updated = bookingRepo.findById(booking.getBookingId()).get();
//        assertEquals("CANCELLED", updated.getBookingStatus());
//    }
//
//    @Test
//    void testCancelBooking_shouldFailForWrongUser() {
//        service.bookTrain("john", testTrain.getTrainName(), travelDate, "Bangalore", "Chennai");
//        Booking booking = bookingRepo.findAll().get(0);
//
//        boolean cancelled = service.cancelBooking(booking.getBookingId(), "mike");
//        assertFalse(cancelled);
//    }
//
//    // ---------------------------------------------------
//    // ✅ getUserBookings()
//    // ---------------------------------------------------
//    @Test
//    void testGetUserBookings_shouldReturnAllBookings() {
//        service.bookTrain("john", testTrain.getTrainName(), travelDate, "Bangalore", "Chennai");
//        List<Booking> bookings = service.getUserBookings("john");
//
//        assertEquals(1, bookings.size());
//        assertEquals("Bangalore", bookings.get(0).getSource());
//    }
//}
