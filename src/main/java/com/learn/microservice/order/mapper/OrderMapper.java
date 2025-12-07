package com.learn.microservice.order.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.learn.microservice.order.dto.OrderDTO;
import com.learn.microservice.order.entity.Order;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {
	Order mapOrderDTOToOrder(OrderDTO orderDTO);
	OrderDTO mapOrderToOrderDTO(Order order);
}
