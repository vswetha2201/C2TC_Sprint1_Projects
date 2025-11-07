package com.tnsif.orderservices.services;

import com.tnsif.orderservices.entities.Order;
import java.util.List;
import java.util.Optional;

public interface OrderService {
    Order createOrder(Order order);                 // 1
    List<Order> getAllOrders();                     // 2
    Optional<Order> getOrderById(Long id);          // 3
    Order updateOrder(Long id, Order order);        // 4
    void deleteOrder(Long id);                      // 5
}
