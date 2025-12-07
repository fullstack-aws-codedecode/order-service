package com.learn.microservice.order.entity;

import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.learn.microservice.order.dto.FoodItemDTO;
import com.learn.microservice.order.dto.Restaurant;
import com.learn.microservice.order.dto.UserDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document("order")
public class Order {
	private Integer orderId;
	
	@JsonProperty("foodItemsList")
	private List<FoodItemDTO> foodItemList;
	
	private Restaurant restaurant;
	private UserDTO userDTO;
}
