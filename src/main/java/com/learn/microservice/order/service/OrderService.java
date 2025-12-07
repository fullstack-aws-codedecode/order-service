package com.learn.microservice.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.learn.microservice.order.dto.OrderDTO;
import com.learn.microservice.order.dto.OrderDTOFromFE;
import com.learn.microservice.order.dto.UserDTO;
import com.learn.microservice.order.entity.Order;
import com.learn.microservice.order.mapper.OrderMapper;
import com.learn.microservice.order.repo.OrderRepo;

@Service
public class OrderService {

	// 1. Declare the mapper field
	private final OrderMapper orderMapper;
	
	// 2. Inject it via constructor (Spring's recommended way)
	@Autowired
	public OrderService(OrderMapper orderMapper) {
		this.orderMapper = orderMapper;
	}
	
	@Autowired
	OrderRepo orderRepo;
	
	@Autowired
	SequenceGenerator sequenceGenerator;
	
	@Autowired
	RestTemplate restTemplate;
	
	public OrderDTO saveOrderInDb(OrderDTOFromFE orderDetails) {
		Integer newOrderId = sequenceGenerator.generateNextOrderId();		
		UserDTO userDTO = fetchUserDetailsFromUserId(orderDetails.getUserId());		
		Order orderToBeSaved = new Order(newOrderId, orderDetails.getFoodItemList(), orderDetails.getRestaurant(),userDTO);		
		orderRepo.save(orderToBeSaved);		
		return orderMapper.mapOrderToOrderDTO(orderToBeSaved);
	}

	private UserDTO fetchUserDetailsFromUserId(Integer userId) {
		return restTemplate.getForObject("http://USER-SERVICE/user/fetchUserById/"+userId, UserDTO.class);
	}
}
