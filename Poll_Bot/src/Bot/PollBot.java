package Bot;

import commands.StartCommand;
import commands.PollCommand;
import model.PollResult;
import model.UserSession;
import service.ResultStorageService;
import service.SessionService;
import utils.QuestionProvider;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class PollBot extends TelegramLongPollingBot {

    private final SessionService sessionService;
    private final ResultStorageService storageService;
    private final QuestionProvider questionProvider;
    private final StartCommand startCommand;
    private final PollCommand pollCommand;

    public PollBot(BotConfig config, SessionService sessionService, ResultStorageService storageService) {
        super(config.getBotToken());
        this.sessionService = sessionService;
        this.storageService = storageService;
        this.questionProvider = new QuestionProvider();
        this.startCommand = new StartCommand(config.getBotToken());
        this.pollCommand = new PollCommand(sessionService, questionProvider);
    }

    @Override
    public String getBotUsername() {
        return "YOUR_BOT_USERNAME"; // Замени на реальный username
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            Message message = update.getMessage();
            String text = message.getText();
            long chatId = message.getChatId();

            if ("/start".equals(text)) {
                startCommand.execute(message);
            } else if ("/poll".equals(text)) {
                pollCommand.execute(message);
            } else {
                if (sessionService.hasSession(chatId)) {
                    UserSession session = sessionService.getSession(chatId);
                    session.addAnswer(text);

                    if (!session.isFinished()) {
                        sendNextQuestion(chatId, session);
                    } else {
                        finishPoll(chatId, session);
                    }
                } else {
                    sendText(chatId, "Начните опрос с помощью /poll");
                }
            }
        }
    }

    private void sendNextQuestion(long chatId, UserSession session) {
        int index = session.getCurrentQuestionIndex();
        String question = questionProvider.getQuestion(index);

        sendText(chatId, question);
    }

    private void finishPoll(long chatId, UserSession session) {
        sendText(chatId, "Спасибо за участие в опросе!");

        PollResult result = new PollResult(chatId, session);
        storageService.save(result);

        sessionService.removeSession(chatId);
    }

    private void sendText(long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(String.valueOf(chatId));
        message.setText(text);

        try {
            execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}