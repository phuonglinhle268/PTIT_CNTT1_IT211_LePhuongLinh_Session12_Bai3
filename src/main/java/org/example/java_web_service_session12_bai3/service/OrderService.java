package org.example.java_web_service_session12_bai3.service;

import org.example.java_web_service_session12_bai3.entity.Order;

import java.util.List;

public interface OrderService {

    List<Order> getAllOrders();

    Order getOrderById(Long id);

    Order addOrder(Order order);

    Order updateOrder(Long id, Order order);

    void deleteOrder(Long id);
}
