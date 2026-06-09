package com.notification.notificationengine.channel;

import com.notification.notificationengine.dto.NotificationEvent;
import org.springframework.stereotype.Service;

@Service
public class EmailChannel implements NotificationChannel {
    @Override
    public void send(NotificationEvent event) {
        int retries = 3;
        for (int i = 1; i <= retries; i++) {
            try {
                throw new RuntimeException("Email Service Down");
            } catch (Exception e) {
                System.out.println("Retry Attempt: " + i);
                if (i == retries) {
                    System.out.println("Email Failed Permanently!");
                    throw e;
                }
            }
        }
    }
}

