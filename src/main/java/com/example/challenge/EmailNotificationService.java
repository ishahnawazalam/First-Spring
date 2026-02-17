package com.example.challenge;

public class EmailNotificationService implements NotificationService{
    public void send(String message){
        System.out.println("Email: "+ message);
    }

}
