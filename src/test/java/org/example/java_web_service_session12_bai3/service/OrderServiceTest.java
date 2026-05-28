package org.example.java_web_service_session12_bai3.service;

import static org.junit.jupiter.api.Assertions.*;

import org.example.java_web_service_session12_bai3.entity.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private OrderServiceImpl orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderServiceImpl();

        orderService.addOrder(
                new Order(null, "An", "Laptop", 1, 1500.0)
        );
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {

        List<Order> orders = orderService.getAllOrders();

        assertFalse(orders.isEmpty());
    }

    @Test
    void getOrderById_Found() {
        Order order = orderService.getOrderById(1L);

        assertNotNull(order);

        assertEquals("An", order.getCustomerName());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {

        assertThrows(RuntimeException.class, () -> orderService.getOrderById(99L));
    }

    @Test
    void addOrder_Success() {

        Order newOrder = new Order(null, "Nam", "Phone", 2, 1000.0);

        Order savedOrder = orderService.addOrder(newOrder);

        assertNotNull(savedOrder.getId());

        assertEquals(2L, savedOrder.getId());
    }

    @Test
    void updateOrder_Success() {

        Order updatedOrder = new Order(null, "Nguyen", "Bàn phím", 5, 200.0);

        Order result = orderService.updateOrder(1L, updatedOrder);

        assertEquals("nguyen", result.getCustomerName());

        assertEquals("Bàn phím", result.getProduct());
    }

    @Test
    void deleteOrder_RemovesElement() {

        orderService.deleteOrder(1L);

        assertEquals(0, orderService.getAllOrders().size());
    }
}