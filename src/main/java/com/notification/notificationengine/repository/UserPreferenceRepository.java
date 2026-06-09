package com.notification.notificationengine.repository;

import com.notification.notificationengine.entity.UserPreference;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserPreferenceRepository extends JpaRepository<UserPreference,Long> {
    UserPreference findByUserId(long userId);
}
