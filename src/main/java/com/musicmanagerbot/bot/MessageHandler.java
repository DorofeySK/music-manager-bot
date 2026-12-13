package com.musicmanagerbot.bot;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.MessageEntity;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.message.Message;

import com.musicmanagerbot.entities.Event;
import com.musicmanagerbot.entities.Source;
import com.musicmanagerbot.repo.EventRepository;
import com.musicmanagerbot.repo.SourceRepository;

@Component
public class MessageHandler {
	SourceRepository sourceRepo;
	EventRepository eventRepo;
	
	public SendMessage process(Update update) {
		SendMessage rs = null;
		if (update.hasMessage() && update.getMessage().hasText()) {
			Message msg = update.getMessage();
			StringBuilder buildMsg = new StringBuilder();
			for (MessageEntity entity : msg.getEntities()) {
				if (entity.getType().equals("bot_command")) {
					buildMsg.append(processCommand(entity.getText()));
				}
			}
			
			long chatId = update.getMessage().getChatId();
			rs = SendMessage.builder().chatId(chatId).text(buildMsg.toString()).build();	
		}
		return rs;
	}
	
	private String processCommand(String command) {
		return switch (command) {
			case "/add" -> processAdd();
			case "/create_event" -> processCreateEvent();
			case "/read" -> processRead();
			default -> "Unexpected command";
		};
	}
	
	private String processAdd() {
		sourceRepo.insert(new Source(null, null, null, null, null));
		return "Source added";
	}
	
	private String processCreateEvent() {
		eventRepo.insert(new Event(null, null, null, null, false));
		return "Event added";
	}
	
	private String processRead() {
		sourceRepo.findAll();
		return "Readed";
	}
}
