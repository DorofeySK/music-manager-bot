package com.musicmanagerbot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import java.net.Proxy;
import java.net.Proxy.Type;

import com.musicmanagerbot.bot.MusicBot;

@SpringBootApplication
public class MusicManagerBotApplication {

	public static void main(String[] args) throws Exception {
        String token = requireEnv("TELEGRAM_BOT_TOKEN");
        String username = requireEnv("TELEGRAM_BOT_USERNAME");
        TelegramClient telegram = new OkHttpTelegramClient(token);
		try (var app = new TelegramBotsLongPollingApplication()) {
			app.registerBot(token, new MusicBot(telegram, username));
			Thread.currentThread().join();
		}
	}
	
	private static String requireEnv(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Не задана переменная окружения " + name);
        }
        return value.strip();
    }

}
