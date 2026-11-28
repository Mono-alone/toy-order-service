package com.toy_order_service.orderservice;

import com.toy_order_service.orderservice.dto.request.CreateOrderRequestDto;
import com.toy_order_service.orderservice.dto.response.OrderResponseDto;
import com.toy_order_service.orderservice.entity.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderResponseDto orderToDto(Order order);

    Order orderDtoToOrder(CreateOrderRequestDto dto);
}
