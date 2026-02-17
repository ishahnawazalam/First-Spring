package com.example.challenge;

public class UserService {
    NotificationService notificationService;

    // Only through Constructor inject kar rhe so property ki jagah constructor arg use krenge.
    public UserService(NotificationService notificationService){
        this.notificationService = notificationService;
    }

    public void notifyUser(String message){
        notificationService.send(message);
    }
}
