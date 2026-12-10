package com.musicmanagerbot.bot;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.longpolling.BotSession;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import org.telegram.telegrambots.longpolling.starter.AfterBotRegistration;
import org.telegram.telegrambots.longpolling.starter.SpringLongPollingBot;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@SuppressWarnings("deprecation")
@Component
public class MusicBot implements SpringLongPollingBot, LongPollingSingleThreadUpdateConsumer   {

	private final TelegramClient client;
	private final String token;
	
	public MusicBot(@Qualifier("telegramClient") TelegramClient client, @Qualifier("botToken") String token) {
		this.client = client;
		this.token = token;
	}

	@Override
	public void consume(Update update) {
		if (update.hasMessage() && update.getMessage().hasText()) {
			long chatId = update.getMessage().getChatId();
			SendMessage msg = SendMessage.builder().chatId(chatId).text(update.toString()).build();
			try {
				client.execute(msg);
	        } catch (TelegramApiException e) {
	            e.printStackTrace();
	        }
		}
	}

	@Override
	public String getBotToken() {
		return token;
	}

	@Override
	public LongPollingUpdateConsumer getUpdatesConsumer() {
		return this;
	}
	
	@AfterBotRegistration
	public void afterRegistration(BotSession botSession) {
        System.out.println("Registered bot running state is: " + botSession.isRunning());
    }
}
