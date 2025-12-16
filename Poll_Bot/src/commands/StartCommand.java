package commands;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class StartCommand implements Command {
    private final String botToken;

    public StartCommand(String botToken) {
        this.botToken = botToken;
    }

    @Override
    public void execute(Message message) {
        long chatId = message.getChatId();
        SendMessage response = new SendMessage();
        response.setChatId(String.valueOf(chatId));
        response.setText("Привет! Я бот-опросник. Напиши /poll, чтобы начать.");

        try {
            new org.telegram.telegrambots.bots.DefaultAbsSender(this.botToken) {}.execute(response);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}