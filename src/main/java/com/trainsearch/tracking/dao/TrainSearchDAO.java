package com.trainsearch.tracking.dao;

import lombok.Data;

@Data
public class TrainSearchDAO {

    private Long id;
    private String message;

    public TrainSearchDAO(Long id, String trainSavedSuccessfully) {
        this.id = id;
        this.message = trainSavedSuccessfully;
    }
}