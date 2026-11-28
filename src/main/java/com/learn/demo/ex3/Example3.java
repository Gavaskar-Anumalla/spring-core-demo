package com.learn.demo.ex3;


import com.learn.demo.ex3.beans.Vehicle;
import com.learn.demo.ex3.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example3 {
    public static void main(String[] args) {

        System.out.println("Hello and welcome!");

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

        Vehicle vehicle = context.getBean("vehicle", Vehicle.class);
        System.out.println("Vehicle name from spring context : "+vehicle.getName());

        System.out.println("Calling close method Spring application context ");
        context.close();

    }
}