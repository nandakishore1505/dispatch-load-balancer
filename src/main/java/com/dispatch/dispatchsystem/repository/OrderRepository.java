package com.dispatch.dispatchsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dispatch.dispatchsystem.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByAssignedFalse();
}
