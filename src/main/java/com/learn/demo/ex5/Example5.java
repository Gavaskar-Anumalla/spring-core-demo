package com.learn.demo.ex5;

import com.learn.demo.ex5.beans.NotificationController;
import com.learn.demo.ex5.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example5 {

    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

        System.out.println("-".repeat(60));
        System.out.println("Demo of @Primary and @Qualifier ");
        System.out.println("-".repeat(60));

        NotificationController notificationController= context.getBean(NotificationController.class);

        notificationController.getNotificationService().sendNotification();

    }
}
