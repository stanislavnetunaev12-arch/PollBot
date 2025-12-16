import Bot.BotConfig;
import Bot.PollBot;
import storage.JsonResultStorage;
import service.ResultStorageService;
import service.SessionService;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updates.handlers.DefaultBotSession;

public class Main {
    public static void main(String[] args) {
        String botUsername = "YOUR_BOT_USERNAME"; // Замени на реальный username
        String botToken = "YOUR_BOT_TOKEN";       // Замени на реальный token

        BotConfig config = new BotConfig(botUsername, botToken);
        ResultStorageService storageService = new JsonResultStorage();
        SessionService sessionService = new SessionService(3);

        PollBot bot = new PollBot(config, sessionService, storageService);

        TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
        try {
            botsApi.registerBot(bot);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}