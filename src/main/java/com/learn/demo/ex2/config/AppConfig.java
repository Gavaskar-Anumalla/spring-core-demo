package com.learn.demo.ex2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration()
public class AppConfig {

    @Bean(name = "greet")
    public String helloWorld()
    {
        return "Hello World!";
    }

    @Bean("luckyNumber")
    public Integer luckyNumber()
    {
        return 8;
    }
}

