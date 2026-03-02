package com.railway.reservation.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class TrainScheduleId implements Serializable {
    private String trainName;
    private Date travelDate;

    public TrainScheduleId() {}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TrainScheduleId)) return false;
        TrainScheduleId that = (TrainScheduleId) o;
        return Objects.equals(trainName, that.trainName) &&
               Objects.equals(travelDate, that.travelDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(trainName, travelDate);
    }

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
}
