package com.example.challenge;

public class InstagramNotificationService implements NotificationService{

    @Override
    public void send(String message) {
        System.out.println("Instagram: "+ message);
    }
}
