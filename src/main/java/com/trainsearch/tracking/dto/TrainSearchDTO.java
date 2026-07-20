package com.trainsearch.tracking.dto;

import lombok.Data;

@Data
public class TrainSearchDTO {

    private String trainNumber;

    private String fromStation;

    private String toStation;

    private String journeyDate;

    private String coachType;

    public TrainSearchDTO(String coachType, String journeyDate, String toStation, String fromStation, String trainNumber) {
        this.coachType = coachType;
        this.journeyDate = journeyDate;
        this.toStation = toStation;
        this.fromStation = fromStation;
        this.trainNumber = trainNumber;
    }

    public String getCoachType() {
        return coachType;
    }

    public void setCoachType(String coachType) {
        this.coachType = coachType;
    }

    public String getJourneyDate() {
        return journeyDate;
    }

    public void setJourneyDate(String journeyDate) {
        this.journeyDate = journeyDate;
    }

    public String getToStation() {
        return toStation;
    }

    public void setToStation(String toStation) {
        this.toStation = toStation;
    }

    public String getFromStation() {
        return fromStation;
    }

    public void setFromStation(String fromStation) {
        this.fromStation = fromStation;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public void setTrainNumber(String trainNumber) {
        this.trainNumber = trainNumber;
    }
}
