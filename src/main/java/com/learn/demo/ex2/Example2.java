package com.learn.demo.ex2;


import com.learn.demo.ex3.beans.Vehicle;
import com.learn.demo.ex3.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example2 {
    public static void main(String[] args) {


        System.out.println("Hello and welcome!");

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        //Vehicle vehicle = context.getBean(Vehicle.class);

        Vehicle vehicle = context.getBean("audiVehicle", Vehicle.class);

        System.out.println("Vehicle name from spring context : "+vehicle.getName());

        Vehicle vehicle2 = context.getBean("myFavoriteVehicle", Vehicle.class);
        System.out.println("Vehicle name from spring context : "+vehicle2.getName());

        var  vehicle3 = (Vehicle) context.getBean("hondaVehicle");
        System.out.println("Vehicle name from spring context : "+vehicle3.getName());

        /*
         * Usage of @Primary - It helps in resolving the ambiguity when multiple beans
         * of same type exists in the application context. It marks the default bean
         * to be injected when multiple candidates of same type found.
         * */

        var vehicle4 = context.getBean(Vehicle.class);
        System.out.println("Default Vehicle name from spring context : "+vehicle4.getName());

        /*
         *   @Import Demo
         * */

        var hello = context.getBean("greet", String.class);
        System.out.println("Hello world from spring context : "+hello);

        var luckyNumber=context.getBean("luckyNumber", Integer.class);
        System.out.println("LuckyNumber from spring context : "+luckyNumber);
    }
}