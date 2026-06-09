package com.notification.notificationengine.consumer;

import com.notification.notificationengine.dto.NotificationEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
@Service
    public class DLQConsumerService {
     @KafkaListener(
                topics = "notification-dlq",
                groupId = "dlq-group"
        )
     public void consume(NotificationEvent event) {

         System.out.println("DLQ Message Received");
         System.out.println(event.getMessage());
        }
    }
