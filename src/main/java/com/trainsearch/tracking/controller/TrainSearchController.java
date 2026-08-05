package com.trainsearch.tracking.controller;

import com.trainsearch.tracking.dao.TrainSearchDAO;
import com.trainsearch.tracking.dto.NotificationDTO;
import com.trainsearch.tracking.dto.TrainSearchDTO;
import com.trainsearch.tracking.service.TrainSearchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trains")
@CrossOrigin("*")
public class TrainSearchController {

    private final TrainSearchService service;

    public TrainSearchController(TrainSearchService service) {
        this.service = service;
    }

    @PostMapping
    public TrainSearchDAO save(@RequestBody TrainSearchDTO request) {
        return service.saveTrain(request);
    }

    @GetMapping
    public List<TrainSearchDTO> getAllTrains() {
        return service.getAllTrains();
    }
}