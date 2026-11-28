package com.learn.demo.ex3.beans;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class Vehicle {

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Vehicle(String name) {
        this.name = name;
        System.out.println("Vehicle Arg Constructor");
    }

    public Vehicle() {
        System.out.println("Vehicle No-arg Constructor");
    }

    public void sayHello() {
        System.out.println("Printing Hello from Vehicle Component Bean");
    }

    @PostConstruct
    public void initialize() {
        System.out.println("Initializing Vehicle Component Bean");
        this.name="Ferrari";
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Destroying Vehicle Component Bean");
    }
    @Override
    public String toString() {
        return "Vehicle{" +
                "name='" + name + '\'' +
                '}';
    }

}
