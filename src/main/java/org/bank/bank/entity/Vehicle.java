package org.bank.bank.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "vehicle_type", discriminatorType = DiscriminatorType.STRING)
@Table(name = "vehicles")
public abstract class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String manufacturer;
    private String model;
    private int year;
    private String licensePlate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer owner;

    public Vehicle() {}

    public Vehicle(String manufacturer, String model, int year, String licensePlate) {
        this.manufacturer = manufacturer;
        this.model = model;
        this.year = year;
        this.licensePlate = licensePlate;
    }


    public abstract String getVehicleType();

    @Override
    public String toString() {
        return String.format("%s[%s %s %d, plate=%s]",
                getVehicleType(), manufacturer, model, year, licensePlate);
    }
}