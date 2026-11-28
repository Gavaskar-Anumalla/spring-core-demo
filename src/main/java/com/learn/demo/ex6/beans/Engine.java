package com.learn.demo.ex6.beans;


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


    @Override
    public String toString() {
        return "Engine{" +
                "name='" + name + '\'' +
                '}';
    }
}
