package com.sabari.backendjourney.service;

import org.springframework.stereotype.Service;

@Service
public class WhatsappNotificationService implements NotificationService {
    public void sendNotificationMessage(String message) {
        System.out.println("Whatsapp :" + message);
    }
}
