package model;

import java.time.LocalDateTime;

public class PollResult {
    private final Long userId;
    private final LocalDateTime timestamp;
    private final UserSession session;

    public PollResult(Long userId, UserSession session) {
        this.userId = userId;
        this.session = session;
        this.timestamp = LocalDateTime.now();
    }

    public Long getUserId() {
        return userId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public UserSession getSession() {
        return session;
    }
}