package com.learn.microservice.order.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.learn.microservice.order.entity.Order;

@Repository
public interface OrderRepo extends MongoRepository<Order, Integer> {
}

//this is will be mongo repository; not jpa repository.