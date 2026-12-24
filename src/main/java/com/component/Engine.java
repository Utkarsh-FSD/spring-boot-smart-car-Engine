package com.component;

public class Engine {

    private String engineCompany;
    private String fuelType;
    private String manufactureYear;

    public Engine() {
    }

    public String getEngineCompany() {
        return engineCompany;
    }

    public void setEngineCompany(String engineCompany) {
        this.engineCompany = engineCompany;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getManufactureYear() {
        return manufactureYear;
    }

    public void setManufactureYear(String manufactureYear) {
        this.manufactureYear = manufactureYear;
    }

    @Override
    public String toString() {
        return "Engine [engineCompany=" + engineCompany + ", fuelType=" + fuelType + ", manufactureYear="
                + manufactureYear + "]";
    }
}
