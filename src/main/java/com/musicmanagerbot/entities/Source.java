package com.musicmanagerbot.entities;

import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("Source")
public class Source {
	@Id
	private String id;
	
	private String src;
	private Instant addDate;
	private Instant forDate;
	private String user;
	
	public Source(String id, String src, Instant addDate, Instant forDate, String user) {
		super();
		this.id = id;
		this.src = src;
		this.addDate = addDate;
		this.forDate = forDate;
		this.user = user;
	}

	public String getId() {
		return id;
	}

	public String getSrc() {
		return src;
	}

	public Instant getAddDate() {
		return addDate;
	}

	public Instant getForDate() {
		return forDate;
	}

	public String getUser() {
		return user;
	}
	
}
