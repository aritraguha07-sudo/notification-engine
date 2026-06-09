package com.notification.notificationengine.consumer;

import com.notification.notificationengine.channel.*;
import com.notification.notificationengine.dispatcher.NotificationDispatcher;
import com.notification.notificationengine.dto.NotificationEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
@Service
public class KafkaConsumerService {
    private final NotificationDispatcher dispatcher;

    public KafkaConsumerService(NotificationDispatcher dispatcher) {
        this.dispatcher = dispatcher;
    }

    @KafkaListener(topics = "notification-topic", groupId = "notification-group")
    public void listen(NotificationEvent event) {
        System.out.println("Notification received");
        dispatcher.dispatch(event);

    }
}
