package com.trainsearch.tracking.service;

import com.trainsearch.tracking.dao.TrainSearchDAO;
import com.trainsearch.tracking.dto.NotificationDTO;
import com.trainsearch.tracking.dto.TrainSearchDTO;

import java.util.List;

public interface TrainSearchService {
    TrainSearchDAO saveTrain(TrainSearchDTO request);

    List<TrainSearchDTO> getAllTrains();
}