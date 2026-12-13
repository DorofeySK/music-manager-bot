package com.musicmanagerbot.entities;

import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("Event")
public class Event {
	@Id
	private String id;
	
	private String name;
	private Instant startDate;
	private Instant endDate;
	private boolean isActive;
	
	public Event(String id, String name, Instant startDate, Instant endDate, boolean isActive) {
		super();
		this.id = id;
		this.name = name;
		this.startDate = startDate;
		this.endDate = endDate;
		this.isActive = isActive;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Instant getStartDate() {
		return startDate;
	}

	public Instant getEndDate() {
		return endDate;
	}

	public boolean isActive() {
		return isActive;
	}
	
}
