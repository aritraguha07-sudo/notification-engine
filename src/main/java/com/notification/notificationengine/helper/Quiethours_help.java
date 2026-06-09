package com.notification.notificationengine.helper;

import java.time.LocalTime;

public class Quiethours_help {
    public static boolean isQuietHours() {
        LocalTime now = LocalTime.now();
        LocalTime start = LocalTime.of(22, 0);
        LocalTime end = LocalTime.of(7, 0);
        return now.isAfter(start) || now.isBefore(end);
    }
}