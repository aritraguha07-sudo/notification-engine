package com.notification.notificationengine.config;

import com.notification.notificationengine.entity.User;
import com.notification.notificationengine.entity.UserPreference;
import com.notification.notificationengine.repository.UserPreferenceRepository;
import com.notification.notificationengine.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    private final UserRepository userRepository;
    private final UserPreferenceRepository userPreferenceRepository;

    public DataLoader(UserRepository userRepository, UserPreferenceRepository userPreferenceRepository) {
        this.userRepository = userRepository;
        this.userPreferenceRepository = userPreferenceRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        User user = new User();

        user.setName("Aritra");
        user.setEmail("aritra@gmail.com");
        user.setPhoneNumber("99090900090");

        userRepository.save(user);
        UserPreference usp = new UserPreference();
        usp.setUserId(user.getId());
        usp.setEmailEnabled(true);
        usp.setSmsEnabled(false);
        usp.setPushEnabled(true);
        usp.setWhatsappEnabled(false);
        usp.setInAppEnabled(true);
        usp.setDndEnabled(true);

        userPreferenceRepository.save(usp);

    }
}
