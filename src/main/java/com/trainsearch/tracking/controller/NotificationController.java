package com.trainsearch.tracking.controller;

import com.trainsearch.tracking.dto.NotificationDTO;
import com.trainsearch.tracking.service.NotificationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notify")
@CrossOrigin("*")
public class NotificationController {

    private NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public NotificationDTO createNotification(@RequestBody NotificationDTO notification){
        return service.createNotification(notification);
    }
}
