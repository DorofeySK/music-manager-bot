package com.musicmanagerbot.bot;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
public class MessageHandler {
	public SendMessage process(Update update) {
		SendMessage rs = null;
		if (update.hasMessage() && update.getMessage().hasText()) {
			long chatId = update.getMessage().getChatId();
			rs = SendMessage.builder().chatId(chatId).text(update.toString()).build();	
		}
		return rs;
	}
	
	private void processAdd() {
		
	}
	
	private void processCreateEvent() {
		
	}
}
