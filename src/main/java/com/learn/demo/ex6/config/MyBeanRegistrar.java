package com.learn.demo.ex6.config;

import com.learn.demo.ex6.beans.Bike;
import com.learn.demo.ex6.beans.Engine;
import com.learn.demo.ex6.beans.Vehicle;
import org.springframework.beans.factory.BeanRegistrar;
import org.springframework.beans.factory.BeanRegistry;
import org.springframework.core.env.Environment;

import java.util.Random;

public class MyBeanRegistrar implements BeanRegistrar {
    @Override
    public void register(BeanRegistry registry, Environment env) {
        int number = new Random().nextInt(100);
        System.out.println("Generated number ="+number);
        if (number % 2 == 0) {
            System.out.println("EVEN -> Registering VEHICLE + ENGINE");

            //Create an Engine
            registry.registerBean("engine",Engine.class,spec->{
                spec.supplier(context ->{
                    Engine engine=new Engine();
                    engine.setName("V8 Turbo");
                    return engine;
                });
            });

            registry.registerBean("vehicle",Vehicle.class,spec->{
                spec.supplier(context->{
                    Vehicle vehicle = new Vehicle(context.bean(Engine.class));
                    vehicle.setName("Toyota");
                    return vehicle;
                });
            });

        }
        else {
                System.out.println("ODD -> Registering Bike");
                registry.registerBean("bike",Bike.class, spec->{
                    spec.supplier(context->{
                        Bike bike = new Bike();
                        bike.setName("Yamaha R15");
                        return bike;
                    });
                });
        }
    }
}
