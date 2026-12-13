package com.musicmanagerbot.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

import com.musicmanagerbot.entities.Event;

public interface EventRepository extends MongoRepository<Event, String>{
	@Query("{isActive: true}")
	Event findActiveEvent();
	
    @Query("{'isActive': true}")
    @Update("{'$set': {'isActive': false}}")
	void deactiveEvent();
}
