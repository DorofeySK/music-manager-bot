package com.musicmanagerbot.repo;

import java.util.List;

public interface SourceRepository {
	void addSource();
	List<String> readSources();
}
