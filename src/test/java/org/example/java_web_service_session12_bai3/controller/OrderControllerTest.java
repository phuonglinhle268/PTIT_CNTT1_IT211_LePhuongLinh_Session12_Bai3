package org.example.java_web_service_session12_bai3.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.java_web_service_session12_bai3.entity.Order;
import org.example.java_web_service_session12_bai3.service.OrderService;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAllOrders() throws Exception {

        List<Order> orders = List.of(
                new Order(
                        1L,
                        "Linh",
                        "Laptop",
                        1,
                        1500.0
                )
        );

        when(orderService.getAllOrders()).thenReturn(orders);

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].customerName").value("An"));
    }

    @Test
    void testGetOrderById_Found() throws Exception {

        Order order = new Order(
                1L,
                "An",
                "Laptop",
                1,
                1500.0
        );

        when(orderService.getOrderById(1L)).thenReturn(order);

        mockMvc.perform(get("/api/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void testGetOrderById_NotFound() throws Exception {

        when(orderService.getOrderById(99L))
                .thenThrow(new RuntimeException("Không thấy order"));

        mockMvc.perform(get("/api/orders/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testAddOrder() throws Exception {

        Order order = new Order(
                1L,
                "An",
                "Laptop",
                1,
                1500.0
        );

        when(orderService.addOrder(org.mockito.ArgumentMatchers.any(Order.class)))
                .thenReturn(order);

        mockMvc.perform(
                        post("/api/orders")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(
                                        objectMapper.writeValueAsString(order)
                                )
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L));
    }
}