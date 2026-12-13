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
	private final MessageHandler messageHandler;
	
	public MusicBot(@Qualifier("telegramClient") TelegramClient client, @Qualifier("botToken") String token, MessageHandler messageHandler) {
		this.client = client;
		this.token = token;
		this.messageHandler = messageHandler;
	}

	@Override
	public void consume(Update update) {
		SendMessage response = messageHandler.process(update);
		try {
			client.execute(response);
        } catch (TelegramApiException e) {
            e.printStackTrace();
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
