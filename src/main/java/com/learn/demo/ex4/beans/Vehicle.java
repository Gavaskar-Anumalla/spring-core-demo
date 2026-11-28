package com.learn.demo.ex4.beans;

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
        System.out.println("Vehicle Bean is created ");
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "name='" + name + '\'' +
                '}';
    }

}
