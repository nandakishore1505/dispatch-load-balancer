package com.dispatch.dispatchsystem.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.dispatch.dispatchsystem.dto.DispatchPlanResponse;
import com.dispatch.dispatchsystem.dto.DispatchWrapperResponse;
import com.dispatch.dispatchsystem.entity.Order;
import com.dispatch.dispatchsystem.entity.Vehicle;
import com.dispatch.dispatchsystem.exception.DispatchException;
import com.dispatch.dispatchsystem.repository.OrderRepository;
import com.dispatch.dispatchsystem.repository.VehicleRepository;
import com.dispatch.dispatchsystem.util.HaversineUtil;

import jakarta.transaction.Transactional;

@Service
public class DispatchService {

    private static final Logger log =
            LoggerFactory.getLogger(DispatchService.class);

    private final OrderRepository orderRepository;
    private final VehicleRepository vehicleRepository;

    public DispatchService(OrderRepository orderRepository,
                           VehicleRepository vehicleRepository) {
        this.orderRepository = orderRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @Transactional
    public DispatchWrapperResponse generateDispatchPlan() {

        log.info("Starting dispatch plan generation");

        List<Order> orders = orderRepository.findByAssignedFalse();
        List<Vehicle> vehicles = vehicleRepository.findAll();

        log.info("Unassigned orders count: {}", orders.size());
        log.info("Available vehicles count: {}", vehicles.size());

        if (orders.isEmpty() || vehicles.isEmpty()) {
            log.warn("No orders or vehicles available");
            return new DispatchWrapperResponse(List.of());
        }

        orders.sort((o1, o2) ->
                o1.getPriority().ordinal() - o2.getPriority().ordinal());

        Map<Vehicle, List<Order>> assignmentMap = new HashMap<>();

        for (Vehicle vehicle : vehicles) {
            assignmentMap.put(vehicle, new ArrayList<>());
        }

        for (Order order : orders) {

            Vehicle bestVehicle = null;
            double minDistance = Double.MAX_VALUE;

            for (Vehicle vehicle : vehicles) {

                if (vehicle.getRemainingCapacity() >= order.getPackageWeight()) {

                    double distance = HaversineUtil.calculateDistance(
                            vehicle.getCurrentLatitude(),
                            vehicle.getCurrentLongitude(),
                            order.getLatitude(),
                            order.getLongitude());

                    if (distance < minDistance) {
                        minDistance = distance;
                        bestVehicle = vehicle;
                    }
                }
            }

            if (bestVehicle == null) {
                log.error("Order {} cannot be assigned due to capacity limits",
                        order.getOrderId());
                throw new DispatchException(
                        "Order " + order.getOrderId() +
                        " cannot be assigned due to capacity constraints"
                );
            }

            bestVehicle.setRemainingCapacity(
                    bestVehicle.getRemainingCapacity() - order.getPackageWeight()
            );

            bestVehicle.setTotalDistance(
                    bestVehicle.getTotalDistance() + minDistance
            );

            order.setAssigned(true);

            assignmentMap.get(bestVehicle).add(order);

            log.info("Assigned order {} to vehicle {}",
                    order.getOrderId(),
                    bestVehicle.getVehicleId());
        }

        orderRepository.saveAll(orders);
        vehicleRepository.saveAll(vehicles);

        List<DispatchPlanResponse> responseList = new ArrayList<>();

        for (Vehicle vehicle : vehicles) {

            List<Order> assignedOrders = assignmentMap.get(vehicle);

            if (!assignedOrders.isEmpty()) {

                int totalLoad =
                        vehicle.getCapacity() - vehicle.getRemainingCapacity();

                responseList.add(
                        new DispatchPlanResponse(
                                vehicle.getVehicleId(),
                                totalLoad,
                                Math.round(vehicle.getTotalDistance()) + " km",
                                assignedOrders
                        )
                );
            }
        }

        log.info("Dispatch plan generation completed");

        return new DispatchWrapperResponse(responseList);
    }
}
