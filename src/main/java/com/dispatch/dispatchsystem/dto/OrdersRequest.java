package com.dispatch.dispatchsystem.dto;

import java.util.List;

import com.dispatch.dispatchsystem.entity.Order;

public class OrdersRequest {

    private List<Order> orders;

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}
