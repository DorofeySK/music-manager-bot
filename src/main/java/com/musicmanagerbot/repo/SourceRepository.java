package com.musicmanagerbot.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.musicmanagerbot.entities.Source;

public interface SourceRepository extends MongoRepository<Source, String> {
	@Query("{user: '?0'}")
	List<String> findSourcesByUser(String user);
	
	Optional<Source> findTopByUserSourceByForDateDesc(String user);
}
