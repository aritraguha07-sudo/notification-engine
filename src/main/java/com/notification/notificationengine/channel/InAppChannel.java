package com.notification.notificationengine.channel;

import com.notification.notificationengine.dto.NotificationEvent;
import org.springframework.stereotype.Service;

@Service
public class InAppChannel implements NotificationChannel{
    @Override
    public void send(NotificationEvent event) {
        System.out.println("InApp sent!");
        System.out.println("User ID: " + event.getUserId());
        System.out.println("Message: " + event.getMessage());
    }
}
