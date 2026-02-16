package com.dispatch.dispatchsystem.dto;

import java.util.List;
import com.dispatch.dispatchsystem.entity.Vehicle;

public class VehiclesRequest {

    private List<Vehicle> vehicles;

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }
}
