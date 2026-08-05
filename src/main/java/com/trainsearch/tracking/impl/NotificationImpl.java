package com.trainsearch.tracking.impl;

import com.trainsearch.tracking.dto.NotificationDTO;
import com.trainsearch.tracking.service.NotificationService;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingException;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import org.springframework.stereotype.Service;

@Service
public class NotificationImpl implements NotificationService {

    @Override
    public NotificationDTO createNotification(NotificationDTO notification){
        try {

            Message message = Message.builder()
                    .setToken(notification.getDeviceToken())
                    .setNotification(
                            Notification.builder()
                                    .setTitle(notification.getTitle())
                                    .setBody(notification.getMessage())
                                    .build()
                    )
                    .build();

            FirebaseMessaging.getInstance().send(message);

        } catch (FirebaseMessagingException e) {
            throw new RuntimeException("Unable to send notification", e);
        }

        return notification;
    }
}
