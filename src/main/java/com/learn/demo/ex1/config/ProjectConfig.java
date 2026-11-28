package com.learn.demo.ex1.config;

import com.learn.demo.ex1.beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {
    /**
     * @return Vehicle bean
     */
    @Bean
    public Vehicle vehicle1() {
        var vehicle = new Vehicle();
        vehicle.setName("Audi");
        return vehicle;
    }

    @Bean
    public Vehicle vehicle2() {
        var vehicle = new Vehicle();
        vehicle.setName("Ferrari");
        return vehicle;
    }

    @Bean
    public Vehicle vehicle3() {
        var vehicle = new Vehicle();
        vehicle.setName("Honda");
        return vehicle;
    }

    @Bean
    public String hello() {
        return "hello";
    }

    @Bean
    Integer bean() {
        return 4;
    }
}
