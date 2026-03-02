package com.railway.reservation.entities;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@IdClass(TrainScheduleId.class)
@Table(name = "train_schedule")
public class TrainSchedule {

    @Id
    @Column(name = "train_name")
    private String trainName;

    @Id
    @Temporal(TemporalType.DATE)
    private Date travelDate;

    private int availableSeats;

    @ManyToOne
    @JoinColumn(name = "train_name", insertable = false, updatable = false)
    private Train train;

    public TrainSchedule(String trainName, Date travelDate, int availableSeats, Train train) {
        this.trainName = trainName;
        this.travelDate = travelDate;
        this.availableSeats = availableSeats;
        this.train = train;
    }

    public TrainSchedule(){}

    // ✅ Getters & Setters
    public String getTrainName() {
        return trainName;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public Date getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(Date travelDate) {
        this.travelDate = travelDate;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }
}
