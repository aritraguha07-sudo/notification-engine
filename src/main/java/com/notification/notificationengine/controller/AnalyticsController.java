package com.notification.notificationengine.controller;

import com.notification.notificationengine.repository.NotificationLogRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {
    private final NotificationLogRepository nlr;

    public AnalyticsController(NotificationLogRepository nlr) {
        this.nlr = nlr;
    }
    @GetMapping("/total")
    public long total() {
        return nlr.count();
    }
    @GetMapping("/success")
    public long success() {
        return nlr.countByStatus("SUCCESS");
    }
    @GetMapping("/failed")
    public long failed() {
        return nlr.countByStatus("FAILED");
    }
    @GetMapping("/email")
    public long email() {
        return nlr.countByChannel("EMAIL");
    }
    @GetMapping("/summary")
    public Map<String, Long> summary() {
        Map<String, Long> data = new HashMap<>();
        data.put("total", nlr.count());
        data.put("success", nlr.countByStatus("SUCCESS"));
        data.put("failed", nlr.countByStatus("FAILED"));
        data.put("email", nlr.countByChannel("EMAIL"));
        data.put("sms", nlr.countByChannel("SMS"));
        data.put("push", nlr.countByChannel("PUSH"));

        return data;
    }
}


