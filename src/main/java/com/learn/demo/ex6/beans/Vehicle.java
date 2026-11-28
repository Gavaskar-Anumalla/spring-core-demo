package com.learn.demo.ex6.beans;

public class Vehicle {

    private String name;
    private Engine engine;
    public Vehicle(Engine engine) {
        this.engine = engine;
        System.out.println("VEHICLE Bean Created");
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Vehicle() {
        System.out.println("Vehicle Bean is created ");
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "name='" + name + '\'' +
                '}';
    }

}
