package org.bank.bank.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@DiscriminatorValue("TRUCK")
public class Truck extends Vehicle {

    private double cargoCapacity; // in tons
    private int numberOfAxles;
    private boolean hasRefrigeration;
    private double fuelTankCapacity; // in liters
    private double length; // in meters

    public Truck() {}

    public Truck(String manufacturer, String model, int year, String licensePlate,
                 double cargoCapacity, int numberOfAxles, boolean hasRefrigeration) {
        super(manufacturer, model, year, licensePlate);
        this.cargoCapacity = cargoCapacity;
        this.numberOfAxles = numberOfAxles;
        this.hasRefrigeration = hasRefrigeration;
    }


    @Override
    public String getVehicleType() {
        return "Truck";
    }
}