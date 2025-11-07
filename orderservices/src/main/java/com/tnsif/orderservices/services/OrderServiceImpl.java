package com.tnsif.orderservices.services;


import com.tnsif.orderservices.entities.Order;
import com.tnsif.orderservices.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Autowired
    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order createOrder(Order order) {
        // Ensure order date is present
        if (order.getOrderDate() == null) {
            order.setOrderDate(java.time.LocalDate.now());
        }
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    @Override
    public Order updateOrder(Long id, Order updatedOrder) {
        return orderRepository.findById(id).map(existing -> {
            existing.setCustomerName(updatedOrder.getCustomerName());
            existing.setProductName(updatedOrder.getProductName());
            existing.setQuantity(updatedOrder.getQuantity());
            existing.setPrice(updatedOrder.getPrice());
            existing.setStatus(updatedOrder.getStatus());
            existing.setOrderDate(updatedOrder.getOrderDate() != null ? updatedOrder.getOrderDate() : existing.getOrderDate());
            return orderRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    @Override
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}
