package com.seowon.coding.domain.repository;

import com.seowon.coding.domain.model.Order;

public class OrderRepositoryImpl {
    private final OrderRepository orderRepository;

    public OrderRepositoryImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public void deleteOrder(long id){
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }

    public Order updateOrder(Long id, Order order) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        order.setId(id);
        return orderRepository.save(order);
    }
}
