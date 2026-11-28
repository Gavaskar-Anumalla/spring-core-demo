package com.learn.demo.ex5.beans;

import org.springframework.stereotype.Component;

@Component("smsNotificationService")
public class SMSNotificationService implements NotificationService{
    @Override
    public void sendNotification() {
        System.out.println("Notification sent via SMS ");
    }
}
