package com.learn.demo.ex2.config;

import com.learn.demo.ex2.beans.Vehicle;
import org.springframework.context.annotation.*;

@Configuration
@Import({AppConfig.class})
public class ProjectConfig {

    @Bean(name = "audiVehicle")
    public Vehicle vehicle1() {
        var vehicle = new Vehicle();
        vehicle.setName("Audi");
        return vehicle;
    }

    @Bean(value = {"ferrariVehicle","myFavoriteVehicle"})
    @Primary
    public Vehicle vehicle2() {
        var vehicle = new Vehicle();
        vehicle.setName("Ferrari");
        return vehicle;
    }

    @Bean("hondaVehicle")
    @Description("Represents a Vehicle of Type Honda")
    public Vehicle vehicle3() {
        var vehicle = new Vehicle();
        vehicle.setName("Honda");
        return vehicle;
    }

}
