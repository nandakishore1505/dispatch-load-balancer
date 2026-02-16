package com.dispatch.dispatchsystem.dto;

import java.util.List;

import com.dispatch.dispatchsystem.entity.Order;

public class DispatchPlanResponse {

    private String vehicleId;
    private int totalLoad;
    private String totalDistance;
    private List<Order> assignedOrders;

    public DispatchPlanResponse(String vehicleId,
                                int totalLoad,
                                String totalDistance,
                                List<Order> assignedOrders) {
        this.vehicleId = vehicleId;
        this.totalLoad = totalLoad;
        this.totalDistance = totalDistance;
        this.assignedOrders = assignedOrders;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public int getTotalLoad() {
        return totalLoad;
    }

    public String getTotalDistance() {
        return totalDistance;
    }

    public List<Order> getAssignedOrders() {
        return assignedOrders;
    }
}
