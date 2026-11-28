package com.learn.demo.ex6;

import com.learn.demo.ex6.beans.Bike;
import com.learn.demo.ex6.beans.Engine;
import com.learn.demo.ex6.beans.Vehicle;
import com.learn.demo.ex6.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example6 {
    public static void main(String[] args) {
        var applicationContext = new AnnotationConfigApplicationContext(ProjectConfig.class);

        if(applicationContext.containsBean("engine")){
            Engine engine = (Engine) applicationContext.getBean("engine");
            System.out.println("Engine Name from Context: " + engine.getName());
        }

        if(applicationContext.containsBean("vehicle")){
            Vehicle vehicle = (Vehicle) applicationContext.getBean("vehicle");
            System.out.println("Vehicle Name from Context: " + vehicle.getName());
            System.out.println("Engine name that vehicle owns from Context: "+vehicle.getEngine());
        }

        if(applicationContext.containsBean("bike")){
            Bike bike = (Bike) applicationContext.getBean("bike");
            System.out.println("Bike Name from Context: " + bike.getName());
        }
    }
}
