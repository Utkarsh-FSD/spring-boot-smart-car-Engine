package com.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("Smart-CAR")
public class Car {

    @Autowired
    private Engine engine;

    @Value("${carBrand}")
    private String carBrand;

    @Value("${carModel}")
    private String carModel;

    private boolean isRunning;

    public Car() {
    }

    public void startCar() {
        String fuel = engine.getFuelType();

        if (fuel.equalsIgnoreCase("Electric")) {
            this.setRunning(true);
            System.out.println(carBrand + " " + carModel + " started silently! (Eco Mode Active)");
        } else {
            this.setRunning(true);
            System.out.println(carBrand + " " + carModel + " started with " + fuel + " engine! (Standard Mode)");
        }
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public String getCarBrand() {
        return carBrand;
    }

    public void setCarBrand(String carBrand) {
        this.carBrand = carBrand;
    }

    public String getCarModel() {
        return carModel;
    }

    public void setCarModel(String carModel) {
        this.carModel = carModel;
    }

    public boolean isRunning() {
        return isRunning;
    }

    public void setRunning(boolean isRunning) {
        this.isRunning = isRunning;
    }

    @Override
    public String toString() {
        return "Car [carBrand=" + carBrand + ", carModel=" + carModel + ", isRunning=" + isRunning + "]";
    }
}
