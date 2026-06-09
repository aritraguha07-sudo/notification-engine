package com.notification.notificationengine.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class UserPreference {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private boolean emailEnabled;
    private boolean smsEnabled;
    private boolean pushEnabled;
    private boolean whatsappEnabled;
    private boolean inAppEnabled;
    private boolean dndEnabled;
}
