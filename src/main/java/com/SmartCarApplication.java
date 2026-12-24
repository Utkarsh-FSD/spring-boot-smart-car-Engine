package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

import com.component.Car;
import com.component.Engine;

@SpringBootApplication
public class SmartCarApplication {

    @Autowired
    private Environment environment;

    @Bean
    public Engine engine() {
        Engine engine = new Engine();
        engine.setEngineCompany(environment.getProperty("engineCompany"));
        engine.setFuelType(environment.getProperty("fuelType"));
        engine.setManufactureYear(environment.getProperty("manufactureYear"));
        return engine;
    }

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SmartCarApplication.class, args);

        Engine engineBean = context.getBean("engine", Engine.class);
        System.out.println(engineBean);

        Car carBean = context.getBean("Smart-CAR", Car.class);
        carBean.startCar();
    }
}
