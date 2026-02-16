package com.dispatch.dispatchsystem.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.dispatch.dispatchsystem.dto.ApiResponse;
import com.dispatch.dispatchsystem.dto.OrdersRequest;
import com.dispatch.dispatchsystem.dto.VehiclesRequest;
import com.dispatch.dispatchsystem.entity.Order;
import com.dispatch.dispatchsystem.entity.Vehicle;
import com.dispatch.dispatchsystem.repository.OrderRepository;
import com.dispatch.dispatchsystem.repository.VehicleRepository;
import com.dispatch.dispatchsystem.service.DispatchService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/dispatch")
public class DispatchController {

    private final OrderRepository orderRepository;
    private final VehicleRepository vehicleRepository;
    private final DispatchService dispatchService;

    public DispatchController(OrderRepository orderRepository,
                              VehicleRepository vehicleRepository,
                              DispatchService dispatchService) {
        this.orderRepository = orderRepository;
        this.vehicleRepository = vehicleRepository;
        this.dispatchService = dispatchService;
    }

    // 1️⃣ Add Orders
    @PostMapping("/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse addOrders(@Valid @RequestBody OrdersRequest request) {

        if (request.getOrders() == null || request.getOrders().isEmpty()) {
            throw new RuntimeException("Orders list cannot be empty");
        }

        orderRepository.saveAll(request.getOrders());
        return new ApiResponse("Delivery orders accepted.", "success");
    }

    // 2️⃣ Add Vehicles
    @PostMapping("/vehicles")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse addVehicles(@Valid @RequestBody VehiclesRequest request) {

        if (request.getVehicles() == null || request.getVehicles().isEmpty()) {
            throw new RuntimeException("Vehicles list cannot be empty");
        }

        vehicleRepository.saveAll(request.getVehicles());
        return new ApiResponse("Vehicle details accepted.", "success");
    }

    // 3️⃣ Generate Dispatch Plan
    @GetMapping("/plan")
    public Object generatePlan() {
        return dispatchService.generateDispatchPlan();
    }

    // 4️⃣ Reset System
    @PostMapping("/reset")
    public ApiResponse resetSystem() {

        List<Order> orders = orderRepository.findAll();
        List<Vehicle> vehicles = vehicleRepository.findAll();

        for (Order order : orders) {
            order.setAssigned(false);
        }

        for (Vehicle vehicle : vehicles) {
            vehicle.setRemainingCapacity(vehicle.getCapacity());
            vehicle.setTotalDistance(0);
        }

        orderRepository.saveAll(orders);
        vehicleRepository.saveAll(vehicles);

        return new ApiResponse("System reset successfully.", "success");
    }
}
