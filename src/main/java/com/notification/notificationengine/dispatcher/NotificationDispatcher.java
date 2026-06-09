package com.notification.notificationengine.dispatcher;

import com.notification.notificationengine.channel.*;
import com.notification.notificationengine.dto.NotificationEvent;
import com.notification.notificationengine.entity.Notificationlog;
import com.notification.notificationengine.entity.UserPreference;
import com.notification.notificationengine.helper.Quiethours_help;
import com.notification.notificationengine.producer.DLQProducerService;
import com.notification.notificationengine.repository.NotificationLogRepository;
import com.notification.notificationengine.repository.UserPreferenceRepository;
import com.notification.notificationengine.service.TemplateService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class NotificationDispatcher {
    private final EmailChannel emailChannel;
    private final InAppChannel inAppChannel;
    private final PushChannel pushChannel;
    private final SMSChannel smsChannel;
    private final UserPreferenceRepository upr;
    private final NotificationLogRepository nlr;
    private final DLQProducerService dps;
    private final TemplateService ts;

    public NotificationDispatcher(EmailChannel emailChannel, InAppChannel inAppChannel, PushChannel pushChannel, SMSChannel smsChannel, WhatsappChannel wtsChannel, UserPreferenceRepository upr, NotificationLogRepository nlr, DLQProducerService dps, TemplateService ts) {
        this.emailChannel = emailChannel;
        this.inAppChannel = inAppChannel;
        this.pushChannel = pushChannel;
        this.smsChannel = smsChannel;
        this.upr = upr;
        this.nlr = nlr;
        this.dps = dps;
        this.ts = ts;
    }

    public void dispatch(NotificationEvent event) {
        UserPreference pref = upr.findByUserId(event.getUserId());
        if (pref == null) {
            System.out.println("Preference not found for user: " + event.getUserId());
            return;
        }
        if(event.getEventType().equals("TRANSACTION_SUCCESS")) {
            long count = nlr.countByUserIdAndEventType(
                    event.getUserId(), event.getEventType());
            if(count >= 5){
                System.out.println("Frequency Cap Reached");
                return;
            }
            if(Quiethours_help.isQuietHours()){
                System.out.println("Notification Blocked: Quiet Hours");
                return;
            }
            try {
                String message = ts.getTemplate(
                        event.getEventType(),
                        "Aritra",
                        "5000");
                event.setMessage(message);
                emailChannel.send(event);
                Notificationlog log = new Notificationlog();
                log.setUserId(event.getUserId());
                log.setEventType(event.getEventType());
                log.setChannel("EMAIL");
                log.setStatus("SUCCESS");
                log.setTimestamp(LocalDateTime.now());
                nlr.save(log);
            } catch (Exception e) {
                Notificationlog log = new Notificationlog();

                log.setUserId(event.getUserId());
                log.setEventType(event.getEventType());
                log.setChannel("EMAIL");
                log.setStatus("FAILED");
                log.setTimestamp(LocalDateTime.now());
                dps.sendToDLQ(event);
                nlr.save(log);
            }
            if(pref.isSmsEnabled()) {
                smsChannel.send(event);
                Notificationlog log = new Notificationlog();
                log.setUserId(event.getUserId());
                log.setEventType(event.getEventType());
                log.setChannel("SMS");
                log.setStatus("SUCCESS");
                log.setTimestamp(LocalDateTime.now());
                nlr.save(log);
            }
        }
        if(event.getEventType().equals("PRICE_ALERT")){
            if(pref.isPushEnabled()) {
                pushChannel.send(event);
                Notificationlog log = new Notificationlog();
                log.setUserId(event.getUserId());
                log.setEventType(event.getEventType());
                log.setChannel("PUSH");
                log.setStatus("SUCCESS");
                log.setTimestamp(LocalDateTime.now());
                nlr.save(log);
            }
        }
        if(event.getEventType().equals("REGULATORY_NOTICE")){
            if(pref.isEmailEnabled()) {
                try {
                    String message = ts.getTemplate(
                            event.getEventType(),
                            "Aritra",
                            "5000");
                    event.setMessage(message);
                    emailChannel.send(event);
                    Notificationlog log = new Notificationlog();
                    log.setUserId(event.getUserId());
                    log.setEventType(event.getEventType());
                    log.setChannel("EMAIL");
                    log.setStatus("SUCCESS");
                    log.setTimestamp(LocalDateTime.now());
                    nlr.save(log);
                } catch (Exception e) {
                    Notificationlog log = new Notificationlog();

                    log.setUserId(event.getUserId());
                    log.setEventType(event.getEventType());
                    log.setChannel("EMAIL");
                    log.setStatus("FAILED");

                    nlr.save(log);
                }
            }
            if(pref.isInAppEnabled()) {
                inAppChannel.send(event);
                Notificationlog log = new Notificationlog();
                log.setUserId(event.getUserId());
                log.setEventType(event.getEventType());
                log.setChannel("INAPP");
                log.setStatus("SUCCESS");
                log.setTimestamp(LocalDateTime.now());
                nlr.save(log);
            }
        }
        if(event.getEventType().equals("MARGIN_CALL")){
            if(pref.isDndEnabled()){
                System.out.println("Blocked due to DND");
                return;
            }else{
                smsChannel.send(event);
            }
            if(pref.isSmsEnabled()) {
                smsChannel.send(event);
                Notificationlog log = new Notificationlog();
                log.setUserId(event.getUserId());
                log.setEventType(event.getEventType());
                log.setChannel("SMS");
                log.setStatus("SUCCESS");
                log.setTimestamp(LocalDateTime.now());
                nlr.save(log);
            }
            if(pref.isPushEnabled()) {
                pushChannel.send(event);
                Notificationlog log = new Notificationlog();
                log.setUserId(event.getUserId());
                log.setEventType(event.getEventType());
                log.setChannel("PUSH");
                log.setStatus("SUCCESS");
                log.setTimestamp(LocalDateTime.now());
                nlr.save(log);
            }
            if(pref.isEmailEnabled()) {
                try {
                    String message = ts.getTemplate(
                            event.getEventType(),
                            "Aritra",
                            "5000");
                    event.setMessage(message);
                    emailChannel.send(event);
                    Notificationlog log = new Notificationlog();
                    log.setUserId(event.getUserId());
                    log.setEventType(event.getEventType());
                    log.setChannel("EMAIL");
                    log.setStatus("SUCCESS");
                    log.setTimestamp(LocalDateTime.now());
                    nlr.save(log);
                } catch (Exception e) {
                    Notificationlog log = new Notificationlog();
                    log.setUserId(event.getUserId());
                    log.setEventType(event.getEventType());
                    log.setChannel("EMAIL");
                    log.setStatus("FAILED");
                    nlr.save(log);
                }
            }

        }
    }
}
