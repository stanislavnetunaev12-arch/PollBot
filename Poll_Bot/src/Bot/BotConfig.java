package Bot;

public class BotConfig {
    private final String botUsername;
    private final String botToken;

    public BotConfig(String botUsername, String botToken) {
        this.botUsername = botUsername;
        this.botToken = botToken;
    }

    public String getBotUsername() {
        return botUsername;
    }

    public String getBotToken() {
        return botToken;
    }
}