package commands;

import model.UserSession;
import service.SessionService;
import utils.QuestionProvider;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class PollCommand implements Command {
    private final SessionService sessionService;
    private final QuestionProvider questionProvider;

    public PollCommand(SessionService sessionService, QuestionProvider questionProvider) {
        this.sessionService = sessionService;
        this.questionProvider = questionProvider;
    }

    @Override
    public void execute(Message message) {
        long chatId = message.getChatId();
        UserSession session = sessionService.createSession(chatId);

        sendNextQuestion(chatId, session);
    }

    private void sendNextQuestion(long chatId, UserSession session) {
        int index = session.getCurrentQuestionIndex();
        String question = questionProvider.getQuestion(index);

        SendMessage response = new SendMessage();
        response.setChatId(String.valueOf(chatId));
        response.setText(question);

        try {
            new org.telegram.telegrambots.bots.DefaultAbsSender("TOKEN") {}.execute(response);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}