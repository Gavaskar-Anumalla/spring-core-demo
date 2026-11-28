package com.learn.demo.ex4.config;

import com.learn.demo.ex4.beans.Person;
import com.learn.demo.ex4.beans.Vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.learn.demo.ex4.beans")
public class ProjectConfig {

    // Manual - Bean wiring using Method parameters.
    @Bean
    Person person(Vehicle vehicle) {
        Person person = new Person();
        person.setName("Julia");
        person.setVehicle(vehicle);
        return person;
    }


    @Bean
    Vehicle vehicle() {
        Vehicle vehicle = new Vehicle();
        vehicle.setName("Toyota");
        return vehicle;
    }

    // Manual - Bean wiring using Method Invocation .
  /*  @Bean
    Person person() {
        Person person = new Person();
        person.setName("Julia");
        person.setVehicle(vehicle());
        return person;
    }*/



}
