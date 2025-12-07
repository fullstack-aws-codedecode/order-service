package com.learn.microservice.order.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodItemDTO {
	private int id;
	private String itemName;
	private String itemDescription;
	
	@JsonProperty("veg")
	private boolean isVeg;
	
	private Double price;
	private Integer restaurantId;
	private Integer quantity;
}
