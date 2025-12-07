package com.learn.microservice.order.service;

import static org.springframework.data.mongodb.core.FindAndModifyOptions.options;
import static org.springframework.data.mongodb.core.query.Criteria.where;
import static org.springframework.data.mongodb.core.query.Query.query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.learn.microservice.order.entity.Sequence;

@Service
public class SequenceGenerator {

	@Autowired
	private MongoOperations mongoOperations;
	
	public int generateNextOrderId() {
		Sequence counter = mongoOperations.findAndModify(
				//query( where ("_id").is("sequence")), 
				query(where("_id").is(1)),
				new Update().inc("sequence",1),
				options().returnNew(true).upsert(true), 
				Sequence.class);

		// Check for null in case the findAndModify somehow fails (rare with upsert=true)
        if (counter == null) {
            // Handle the error, maybe throw an exception or return a default
            throw new RuntimeException("Could not generate sequence number.");
        }
        
        return counter.getSequence();
	}
}
