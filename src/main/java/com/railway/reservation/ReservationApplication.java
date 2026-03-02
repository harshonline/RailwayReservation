package com.railway.reservation;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.railway.reservation.entities.Booking;
import com.railway.reservation.entities.Train;
import com.railway.reservation.service.RailwayService;

@SpringBootApplication
public class ReservationApplication {

    public static void main(String[] args) throws Exception {
        var context = SpringApplication.run(ReservationApplication.class, args);
        RailwayService service = context.getBean(RailwayService.class);

        Scanner sc = new Scanner(System.in);
        String currentUser = null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        while (true) {
            if (currentUser == null) {
                System.out.println("--- Railway Reservation ---");
                System.out.println("1. Sign Up");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Choice: ");
                int ch = sc.nextInt(); sc.nextLine();

                if (ch == 1) {
                    System.out.print("Username: "); String u = sc.nextLine();
                    System.out.print("Password: "); String p = sc.nextLine();
                    System.out.print("Full Name: "); String f = sc.nextLine();
                    System.out.print("Email: "); String e = sc.nextLine();
                    if (service.signUp(u, p, f, e)) System.out.println("Signed up!");
                    else System.out.println("Username exists.");
                } else if (ch == 2) {
                    System.out.print("Username: "); String u = sc.nextLine();
                    System.out.print("Password: "); String p = sc.nextLine();
                    if (service.login(u, p)) {
                        currentUser = u;
                        System.out.println("Login successful! Welcome " + u);
                    } else System.out.println("Invalid credentials.");
                } else break;
            } else {
                System.out.println("\n--- Menu ---");
                System.out.println("1. Search & Book Train");
                System.out.println("2. Cancel Booking");
                System.out.println("3. View My Bookings");
                System.out.println("4. Logout");
                System.out.print("Choice: ");
                int ch = sc.nextInt(); sc.nextLine();

                if (ch == 1) {
                    System.out.print("Source: "); String src = sc.nextLine();
                    System.out.print("Destination: "); String dest = sc.nextLine();
                    System.out.print("Date (yyyy-MM-dd): "); String dt = sc.nextLine();
                    Date travelDate = sdf.parse(dt);

                    List<Train> trains = service.searchTrains(src, dest);
                    if (trains.isEmpty()) System.out.println("No trains found.");
                    else {
                        System.out.println("Trains available:");
                        for (int i = 0; i < trains.size(); i++) {
                            Train t = trains.get(i);
                            System.out.printf("%d. %s | Price: %.2f\n", i + 1, t.getTrainName(), t.getPrice());
                        }
                        System.out.print("Select train number: ");
                        int sel = sc.nextInt(); sc.nextLine();
                        if (sel < 1 || sel > trains.size()) System.out.println("Invalid selection.");
                        else {
                            boolean booked = service.bookTrain(currentUser, trains.get(sel - 1).getTrainName(),
                                    travelDate, src, dest);
                            System.out.println(booked ? "Booking successful!" : "No seats available.");
                        }
                    }
                }

                else if (ch == 2) {
                    List<Booking> bookings = service.getUserBookings(currentUser);
                    if (bookings.isEmpty()) System.out.println("No bookings to cancel.");
                    else {
                        System.out.println("Your bookings:");
                        for (Booking b : bookings) {
                            System.out.printf("ID: %d | Train: %s | Date: %s | From: %s To: %s | Status: %s\n",
                                    b.getBookingId(), b.getTrain(), sdf.format(b.getTravelDate()),
                                    b.getSource(), b.getDestination(), b.getBookingStatus());
                        }
                        System.out.print("Enter booking ID to cancel: ");
                        int bid = sc.nextInt(); sc.nextLine();
                        boolean cancelled = service.cancelBooking(bid, currentUser);
                        System.out.println(cancelled ? "Cancelled." : "Cannot cancel.");
                    }
                }

                else if (ch == 3) {
                    List<Booking> bookings = service.getUserBookings(currentUser);
                    if (bookings.isEmpty()) System.out.println("No bookings found.");
                    else {
                        System.out.println("Your bookings:");
                        for (Booking b : bookings) {
                            System.out.printf("ID: %d | Train: %s | Date: %s | From: %s To: %s | Status: %s\n",
                                    b.getBookingId(), b.getTrain(), sdf.format(b.getTravelDate()),
                                    b.getSource(), b.getDestination(), b.getBookingStatus());
                        }
                    }
                }

                else if (ch == 4) currentUser = null;
            }
        }

        System.out.println("Bye!");
        sc.close();
    }
}
