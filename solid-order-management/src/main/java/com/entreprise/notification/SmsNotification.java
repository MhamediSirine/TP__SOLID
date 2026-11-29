package com.entreprise.notification;

import java.util.Objects;

public class SmsNotification implements NotificationService {
    @Override
    public void envoyer(String message) {
        System.out.println("SMS : " + Objects.requireNonNull(message, "message"));
    }
}
