package com.learn.microservice.order.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document("sequence")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sequence {

	@Id
	private Integer id;
	private Integer sequence;
}
