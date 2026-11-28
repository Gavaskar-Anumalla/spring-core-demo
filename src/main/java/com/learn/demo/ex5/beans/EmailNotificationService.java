package com.learn.demo.ex5.beans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("emailNotificationService")
@Primary
public class EmailNotificationService implements NotificationService{
    @Override
    public void sendNotification() {
        System.out.println("Notification sent via Email");
    }
}
