package com.notification.notificationengine.controller;

import com.notification.notificationengine.dto.NotificationEvent;
import com.notification.notificationengine.producer.KafkaProducerService;
import org.springframework.web.bind.annotation.*;
    @RestController
    @RequestMapping("/notifications")
    public class NotificationController {
        private final KafkaProducerService producerService;
        public NotificationController(KafkaProducerService producerService) {
            this.producerService = producerService;
        }
        @PostMapping
        public String sendNotification(@RequestBody NotificationEvent event) {
            producerService.sendNotification(event);
            return "Notification event sent successfully!";
        }
    }

