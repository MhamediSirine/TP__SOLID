package com.entreprise.notification;

import java.util.Objects;

public class EmailNotification implements NotificationService {
    @Override
    public void envoyer(String message) {
        System.out.println("Email : " + Objects.requireNonNull(message, "message"));
    }
}
