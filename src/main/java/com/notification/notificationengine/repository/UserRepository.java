package com.notification.notificationengine.repository;

import com.notification.notificationengine.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
