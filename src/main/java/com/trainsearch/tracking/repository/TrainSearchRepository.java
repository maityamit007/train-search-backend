package com.trainsearch.tracking.repository;

import com.trainsearch.tracking.model.TrainSearchEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainSearchRepository extends JpaRepository<TrainSearchEntity, Long> {
}