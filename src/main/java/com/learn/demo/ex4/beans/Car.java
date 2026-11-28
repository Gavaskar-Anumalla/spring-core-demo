package com.learn.demo.ex4.beans;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {

    private String name;

    //Field injection
    //@Autowired
    private Engine engine;
    @Autowired
    public Car(Engine engine) {
        this.engine = engine;
        System.out.println("Car Bean is created ");
    }

    public Engine getEngine() {
        return engine;
    }

    //Setter Injection
    // @Autowired
    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    @PostConstruct
    private void initialize(){
        System.out.println("initialize Car Bean");
        this.name="Fortuner";
    }

    @Override
    public String toString() {
        return "Car{" +
                "name='" + name + '\'' +
                ", engine=" + engine +
                '}';
    }
}
