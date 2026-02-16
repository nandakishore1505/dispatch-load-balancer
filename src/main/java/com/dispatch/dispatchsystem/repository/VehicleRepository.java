package com.dispatch.dispatchsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dispatch.dispatchsystem.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}
