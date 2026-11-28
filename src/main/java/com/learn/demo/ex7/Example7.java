package com.learn.demo.ex7;

import com.learn.demo.ex7.beans.MyService;
import com.learn.demo.ex7.beans.UserSession;
import com.learn.demo.ex7.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example7 {
    public static void main(String[] args) {
        var context=new AnnotationConfigApplicationContext(ProjectConfig.class);

        System.out.println("-".repeat(60));
        System.out.println("Demo of Singleton bean scope:");
        System.out.println("-".repeat(60));

        var myService1=context.getBean(MyService.class);
        System.out.println("MyService1: "+myService1.hashCode());
        var myService2=context.getBean(MyService.class);
        System.out.println("MyService2: "+myService2.hashCode());

        System.out.println("Is my MyService1 and MyService2 are same - " +myService1.equals(myService2));

        System.out.println("-".repeat(60));
        System.out.println("Demo of Prototype bean scope:");
        System.out.println("-".repeat(60));

        UserSession userSession1 =context.getBean(UserSession.class);
        UserSession userSession2 =context.getBean(UserSession.class);
        System.out.println("User Session1 ID : "+ userSession1.getSessionId());
        System.out.println("User Session2 ID : "+ userSession2.getSessionId());

        System.out.println("User Session1 Hashcode : "+ userSession1.hashCode());
        System.out.println("User Session2 Hashcode : "+ userSession2.hashCode());

        System.out.println("Is my MyService1 and MyService2 are same -"+ userSession1.getSessionId().equals(userSession2.getSessionId()));

    }
}
