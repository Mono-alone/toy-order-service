package com.toy_order_service.orderservice.mapper;

import com.toy_order_service.orderservice.dto.request.CreateOrderRequestDto;
import com.toy_order_service.orderservice.dto.request.UpdateOrderRequestDto;
import com.toy_order_service.orderservice.dto.response.OrderResponseDto;
import com.toy_order_service.orderservice.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderResponseDto orderToDto(Order order);

    Order orderDtoToOrder(CreateOrderRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "amount", ignore = true)
    @Mapping(target = "lineItems", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateOrderFromDto(UpdateOrderRequestDto dto, @MappingTarget Order order);

}
