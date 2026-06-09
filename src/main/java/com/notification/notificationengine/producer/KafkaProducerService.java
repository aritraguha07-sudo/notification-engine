package com.notification.notificationengine.producer;

import com.notification.notificationengine.dto.NotificationEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
    private static final String TOPIC = "notification-topic";
    private final KafkaTemplate<String, NotificationEvent> kafkaTemplate;
    public KafkaProducerService(KafkaTemplate<String, NotificationEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public void sendNotification(NotificationEvent event) {
        kafkaTemplate.send(TOPIC, event);
        System.out.println("Event sent to Kafka: " + event);
    }
}