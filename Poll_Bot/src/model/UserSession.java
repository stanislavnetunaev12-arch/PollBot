package model;

import java.util.HashMap;
import java.util.Map;

public class UserSession {
    private int currentQuestionIndex = 0;
    private final Map<Integer, String> answers = new HashMap<>();
    private final int totalQuestions;

    public UserSession(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public void addAnswer(String answer) {
        answers.put(currentQuestionIndex, answer);
        currentQuestionIndex++;
    }

    public boolean isFinished() {
        return currentQuestionIndex >= totalQuestions;
    }

    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    public Map<Integer, String> getAnswers() {
        return new HashMap<>(answers);
    }
}