package com.learn.demo.ex7.beans;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
//@Lazy
public class UserSession {

    private String sessionId;

    public UserSession() {
        this.sessionId = UUID.randomUUID().toString();
        System.out.println("User Session Bean Created ");
    }

    public String getSessionId() {
        return sessionId;
    }
}
