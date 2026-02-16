package com.dispatch.dispatchsystem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Vehicle ID cannot be blank")
    @Column(unique = true, nullable = false)
    private String vehicleId;

    @Min(value = 1, message = "Capacity must be greater than 0")
    @Column(nullable = false)
    private int capacity;

    @Column(nullable = false)
    private int remainingCapacity;

    @NotNull(message = "Current latitude is required")
    @Column(nullable = false)
    private double currentLatitude;

    @NotNull(message = "Current longitude is required")
    @Column(nullable = false)
    private double currentLongitude;

    @NotBlank(message = "Current address cannot be blank")
    private String currentAddress;

    private double totalDistance = 0.0;

    public Long getId() { return id; }

    public String getVehicleId() { return vehicleId; }
    public void setVehicleId(String vehicleId) { this.vehicleId = vehicleId; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
        this.remainingCapacity = capacity;
    }

    public int getRemainingCapacity() { return remainingCapacity; }
    public void setRemainingCapacity(int remainingCapacity) {
        this.remainingCapacity = remainingCapacity;
    }

    public double getCurrentLatitude() { return currentLatitude; }
    public void setCurrentLatitude(double currentLatitude) {
        this.currentLatitude = currentLatitude;
    }

    public double getCurrentLongitude() { return currentLongitude; }
    public void setCurrentLongitude(double currentLongitude) {
        this.currentLongitude = currentLongitude;
    }

    public String getCurrentAddress() { return currentAddress; }
    public void setCurrentAddress(String currentAddress) {
        this.currentAddress = currentAddress;
    }

    public double getTotalDistance() { return totalDistance; }
    public void setTotalDistance(double totalDistance) {
        this.totalDistance = totalDistance;
    }
}
