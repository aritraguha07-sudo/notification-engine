package com.notification.notificationengine.service;
import org.springframework.stereotype.Service;
@Service
public class TemplateService {
    public String getTemplate(String eventType, String userName, String amount) {
        String template;
        switch (eventType) {
            case "TRANSACTION_SUCCESS":
                template = "Hello {name}, Rs {amount} credited successfully.";
                break;
            case "PRICE_ALERT":
                template = "Hello {name}, Rs {amount} target stock price has been reached.";
                break;
            case "MARGIN_CALL":
                template = "Hello {name}, margin requirements need attention.";
                break;
            case "SIP_REMINDER":
                template = "Hello {name}, your SIP is due tomorrow.";
                break;
            default:
                template = "Hello {name}, you have a new notification.";
        }
        return template
                .replace("{name}", userName)
                .replace("{amount}", amount);
    }
}

