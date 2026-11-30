package com.musicmanagerbot.bot;

import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class MusicBot implements LongPollingUpdateConsumer {

	private final TelegramClient client;
	private final String botUsername;
	
	public MusicBot(TelegramClient client, String botUsername) {
		this.client = client;
		this.botUsername = botUsername.toLowerCase(Locale.ROOT);
	}
	
	@Override
	public void consume(List<Update> updates) {
		updates.forEach(u -> processUpdate(u));
	}
	
	private void processUpdate(Update update) {
		long chatId = update.getMessage().getChatId();
		SendMessage msg = SendMessage.builder().chatId(chatId).text(update.toString()).build();
		try {
			client.execute(msg);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
	}
	
}
