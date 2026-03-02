package com.railway.reservation.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="train")
public class Train {

    @Id
    @Column(name="train_name")
    private String trainName;
    private String source;
    private String destination;
    private String route;
    private int totalSeats=70;
    private double price;

 // One train can have many bookings
    @OneToMany(mappedBy = "train", cascade = CascadeType.ALL)
    private List<Booking> bookings = new ArrayList<>();

    // One train can have many schedules (for different travel dates)
    @OneToMany(mappedBy = "train", cascade = CascadeType.ALL)
    private List<TrainSchedule> schedules = new ArrayList<>();
    
    public Train(String trainName, String source, String destination, String route, double price) {
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.route = route;
        this.price = price;
    }

    public Train() {}

    // Getters and setters
    public String getTrainName() { return trainName; }
    public void setTrainName(String trainName) { this.trainName = trainName; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
