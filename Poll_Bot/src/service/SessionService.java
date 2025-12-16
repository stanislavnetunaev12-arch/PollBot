package service;

import model.UserSession;

import java.util.concurrent.ConcurrentHashMap;

public class SessionService {
    private final ConcurrentHashMap<Long, UserSession> sessions = new ConcurrentHashMap<>();
    private final int totalQuestions;

    public SessionService(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public UserSession createSession(long userId) {
        UserSession session = new UserSession(totalQuestions);
        sessions.put(userId, session);
        return session;
    }

    public UserSession getSession(long userId) {
        return sessions.get(userId);
    }

    public boolean hasSession(long userId) {
        return sessions.containsKey(userId);
    }

    public void removeSession(long userId) {
        sessions.remove(userId);
    }
}