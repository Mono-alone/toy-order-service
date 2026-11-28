package com.toy_order_service.orderservice.service;

import com.toy_order_service.orderservice.OrderMapper;
import com.toy_order_service.orderservice.dto.request.CreateOrderRequestDto;
import com.toy_order_service.orderservice.dto.response.OrderResponseDto;
import com.toy_order_service.orderservice.entity.LineItem;
import com.toy_order_service.orderservice.entity.Order;
import com.toy_order_service.orderservice.enums.Status;
import com.toy_order_service.orderservice.exceptions.InvalidOrderStateException;
import com.toy_order_service.orderservice.exceptions.OrderNotFoundException;
import com.toy_order_service.orderservice.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    private final OrderMapper mapper;

    private final Clock clock;

    public OrderResponseDto createOrder(CreateOrderRequestDto newOrder) {
        var order = mapper.orderDtoToOrder(newOrder);
        order.setStatus(Status.NEW);
        order.setCreatedAt(Instant.now(clock));
        order.setAmount(getSumAmount(order.getLineItems()));

        var savedOrder = orderRepository.save(order);

        return mapper.orderToDto(savedOrder);
    }

    public Order getOrderById(UUID orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    public Order updateOrder(UUID orderId, Order orderToUpdate) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        order.setStatus(orderToUpdate.getStatus());
        order.setLineItems(orderToUpdate.getLineItems());
        order.setAmount(getSumAmount(orderToUpdate.getLineItems()));
        order.setComment(orderToUpdate.getComment());
        order.setCustomer(orderToUpdate.getCustomer());

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public void deleteOrderById(UUID orderId) {
        Order deleteOrder = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
        orderRepository.delete(deleteOrder);
    }

    public void deleteAllOrders() {
        orderRepository.deleteAll();
    }

    @Transactional
    public void pay(UUID orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (!order.getStatus().equals(Status.NEW)) {
            throw new InvalidOrderStateException(order.getStatus(), Status.PAID);
        }
        order.setStatus(Status.PAID);
    }

    @Transactional
    public void ship(UUID orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        switch (order.getStatus()) {
            case NEW, CANCELLED, SHIPPED -> throw new InvalidOrderStateException(order.getStatus(), Status.SHIPPED);
            case PAID -> order.setStatus(Status.SHIPPED);
        }
    }

    @Transactional
    public void cancel(UUID orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (order.getStatus().equals(Status.SHIPPED) || order.getStatus().equals(Status.CANCELLED)) {
            throw new InvalidOrderStateException(order.getStatus(), Status.CANCELLED);
        }
        order.setStatus(Status.CANCELLED);
    }


    private BigDecimal getSumAmount(List<LineItem> lineItems) {
        BigDecimal sum = BigDecimal.ZERO;

        for (LineItem lineItem : lineItems) {
            sum = sum.add(lineItem.getAmount());
        }

        return sum;
    }
}
