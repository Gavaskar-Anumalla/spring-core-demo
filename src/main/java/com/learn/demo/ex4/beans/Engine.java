package com.learn.demo.ex4.beans;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class Engine {

    private String name;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public Engine() {
        System.out.println("Engine Bean is created ");
    }

    @PostConstruct
    private void initialize(){
        System.out.println("initialize Engine Bean");
        this.name="V8";
    }

    @Override
    public String toString() {
        return "Engine{" +
                "name='" + name + '\'' +
                '}';
    }
}
