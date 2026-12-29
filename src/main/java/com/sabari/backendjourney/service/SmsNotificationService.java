package com.sabari.backendjourney.service;

import org.springframework.stereotype.Service;

@Service
public class SmsNotificationService implements NotificationService {
    public void sendNotificationMessage(String message) {
        System.out.println("SMS: " + message);
    }
}
