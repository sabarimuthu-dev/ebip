package com.sabari.backendjourney.service;

import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService implements NotificationService {
    public void sendNotificationMessage(String message) {
        System.out.println("Email: " + message);
    }
}
