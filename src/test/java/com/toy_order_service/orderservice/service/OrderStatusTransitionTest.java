package com.toy_order_service.orderservice.service;

import com.toy_order_service.orderservice.mapper.OrderMapper;
import com.toy_order_service.orderservice.entity.LineItem;
import com.toy_order_service.orderservice.entity.Order;
import com.toy_order_service.orderservice.enums.LineItemType;
import com.toy_order_service.orderservice.enums.Status;
import com.toy_order_service.orderservice.exceptions.InvalidOrderStateException;
import com.toy_order_service.orderservice.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderStatusTransitionTest {

    private static final Instant FIXED_TIME = Instant.parse("2026-11-27T10:00:00Z");

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OrderMapper mapper;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(orderRepository, mapper, Clock.fixed(FIXED_TIME, ZoneOffset.UTC));
    }

    private Order givenOrderWithStatus(Status status) {
        UUID id = UUID.randomUUID();
        List<LineItem> lineItems = List.of(new LineItem("Laptop", LineItemType.ELECTRONICS, new BigDecimal("35.50")));
        Order order = new Order(id, status, "Mikhail", lineItems, "comment", new BigDecimal("35.50"), FIXED_TIME);
        when(orderRepository.findById(id)).thenReturn(Optional.of(order));
        return order;
    }

    // --- pay: only NEW -> PAID is allowed ---

    @ParameterizedTest(name = "pay is rejected when order is {0}")
    @EnumSource(value = Status.class, names = {"PAID", "SHIPPED", "CANCELLED"})
    void payShouldBeRejected(Status initialStatus) {
        Order order = givenOrderWithStatus(initialStatus);

        assertThatThrownBy(() -> orderService.pay(order.getId()))
                .isInstanceOf(InvalidOrderStateException.class)
                .hasMessageContaining(initialStatus.name());

        assertThat(order.getStatus()).isEqualTo(initialStatus);
    }

    // --- ship: only PAID -> SHIPPED is allowed ---

    @ParameterizedTest(name = "ship is rejected when order is {0}")
    @EnumSource(value = Status.class, names = {"NEW", "SHIPPED", "CANCELLED"})
    void shipShouldBeRejected(Status initialStatus) {
        Order order = givenOrderWithStatus(initialStatus);

        assertThatThrownBy(() -> orderService.ship(order.getId()))
                .isInstanceOf(InvalidOrderStateException.class)
                .hasMessageContaining(initialStatus.name());

        assertThat(order.getStatus()).isEqualTo(initialStatus);
    }

    // --- cancel: allowed from NEW and PAID, rejected otherwise ---

    @ParameterizedTest(name = "cancel succeeds when order is {0}")
    @EnumSource(value = Status.class, names = {"NEW", "PAID"})
    void cancelShouldSucceed(Status initialStatus) {
        Order order = givenOrderWithStatus(initialStatus);

        orderService.cancel(order.getId());

        assertThat(order.getStatus()).isEqualTo(Status.CANCELLED);
    }

    @ParameterizedTest(name = "cancel is rejected when order is {0}")
    @EnumSource(value = Status.class, names = {"NEW", "PAID"}, mode = EnumSource.Mode.EXCLUDE)
    void cancelShouldBeRejected(Status initialStatus) {
        Order order = givenOrderWithStatus(initialStatus);

        assertThatThrownBy(() -> orderService.cancel(order.getId()))
                .isInstanceOf(InvalidOrderStateException.class)
                .hasMessageContaining(initialStatus.name());

        assertThat(order.getStatus()).isEqualTo(initialStatus);
    }
}
