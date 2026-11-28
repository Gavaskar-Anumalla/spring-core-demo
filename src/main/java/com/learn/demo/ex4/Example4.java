package com.learn.demo.ex4;


import com.learn.demo.ex4.beans.Car;
import com.learn.demo.ex4.beans.Engine;
import com.learn.demo.ex4.beans.Person;
import com.learn.demo.ex4.beans.Vehicle;
import com.learn.demo.ex4.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example4 {
    public static void main(String[] args) {


        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

        Person person =  context.getBean("person",Person.class);
        Vehicle vehicle = context.getBean("vehicle", Vehicle.class);


        System.out.println("-".repeat(60));
        System.out.println("Demo of Manual Bean Wiring ");
        System.out.println("-".repeat(60));

        System.out.println("Person name from spring context is : "+person.getName());
        System.out.println("Vehicle name from spring context is : "+vehicle.getName());
        System.out.println("Vehicle that Person owns is : "+person.getVehicle());



        //Auto - wiring Demo example
        System.out.println("-".repeat(60));
        System.out.println("Demo of Manual Bean Wiring ");
        System.out.println("-".repeat(60));

        Car car =  context.getBean(Car.class);
        Engine engine = context.getBean( Engine.class);

        System.out.println("Car name from spring context is : "+car.getName());
        System.out.println("Engine name from spring context is : "+engine.getName());
        System.out.println("Engine that Car owns is : "+car.getEngine());


    }
}