package org.bank.bank.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@DiscriminatorValue("CAR")
public class Car extends Vehicle {

    private int numberOfDoors;
    private String fuelType; // PETROL, DIESEL, ELECTRIC, HYBRID
    private boolean hasSunroof;
    private String transmission; // MANUAL, AUTOMATIC
    private double engineSize; // in liters

    public Car() {}

    public Car(String manufacturer, String model, int year, String licensePlate,
               int numberOfDoors, String fuelType, String transmission) {
        super(manufacturer, model, year, licensePlate);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
        this.transmission = transmission;
    }


    @Override
    public String getVehicleType() {
        return "Car";
    }
}