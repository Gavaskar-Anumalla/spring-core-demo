package com.learn.demo.ex1;


import com.learn.demo.ex1.beans.Vehicle;
import com.learn.demo.ex1.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoMainClass {
    public static void main(String[] args) {

        System.out.println("Hello and welcome!");

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        //Vehicle vehicle = context.getBean(Vehicle.class);

        Vehicle vehicle = context.getBean("vehicle1",Vehicle.class);

        System.out.println("Vehicle name from spring context : "+vehicle.getName());

        Vehicle vehicle2 = context.getBean("vehicle2",Vehicle.class);
        System.out.println("Vehicle name from spring context : "+vehicle2.getName());

        var  vehicle3 = (Vehicle) context.getBean("vehicle3");
        System.out.println("Vehicle name from spring context : "+vehicle3.getName());


//        String name = context.getBean( String.class);
//        System.out.println(name);
//
//        Integer randomNumber = context.getBean( Integer.class);
//        System.out.println(randomNumber);


    }
}