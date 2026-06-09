package com.notification.notificationengine.repository;

import com.notification.notificationengine.entity.Notificationlog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationLogRepository extends JpaRepository<Notificationlog, Long> {
    long count();
    long countByStatus(String status);
    long countByChannel(String channel);
    long countByUserIdAndEventType(Long userId, String eventType);
}
