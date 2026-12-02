package com.musicmanagerbot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Proxy.Type;

import com.musicmanagerbot.bot.MusicBot;

@SpringBootApplication
public class MusicManagerBotApplication {
	
	    public static void main(String[] args) {
	        SpringApplication.run(MusicManagerBotApplication.class, args);
	    }

}
