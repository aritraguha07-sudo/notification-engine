package com.notification.notificationengine.channel;

import com.notification.notificationengine.dto.NotificationEvent;

public interface NotificationChannel {
    void send(NotificationEvent event);
}
