package com.trainsearch.tracking.impl;
import com.trainsearch.tracking.dao.TrainSearchDAO;
import com.trainsearch.tracking.dto.TrainSearchDTO;
import com.trainsearch.tracking.model.TrainSearchEntity;
import com.trainsearch.tracking.repository.TrainSearchRepository;
import com.trainsearch.tracking.service.TrainSearchService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainSearchImpl implements TrainSearchService {

    private final TrainSearchRepository repository;

    public TrainSearchImpl(TrainSearchRepository repository) {
        this.repository = repository;
    }

    @Override
    public TrainSearchDAO saveTrain(TrainSearchDTO request) {

        TrainSearchEntity train = new TrainSearchEntity();

        train.setTrainNumber(request.getTrainNumber());
        train.setFromStation(request.getFromStation());
        train.setToStation(request.getToStation());
        train.setJourneyDate(request.getJourneyDate());
        train.setCoachType(request.getCoachType());

        TrainSearchEntity saved = repository.save(train);

        return new TrainSearchDAO(
                saved.getId(),
                "Train saved successfully"
        );
    }

    @Override
    public List<TrainSearchDTO> getAllTrains() {

        List<TrainSearchEntity> trains = repository.findAll();

        return trains.stream()
                .map(train -> new TrainSearchDTO(
                        train.getTrainNumber(),
                        train.getCoachType(),
                        train.getFromStation(),
                        train.getToStation(),
                        train.getJourneyDate()
                ))
                .toList();
    }
}