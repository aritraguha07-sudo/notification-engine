package com.notification.notificationengine.producer;

import com.notification.notificationengine.dto.NotificationEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
@Service
public class DLQProducerService {
    private final KafkaTemplate<String, NotificationEvent> kafkaTemplate;
    public DLQProducerService(KafkaTemplate<String, NotificationEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public void sendToDLQ(NotificationEvent event) {
        kafkaTemplate.send("notification-dlq", event);
    }
}
