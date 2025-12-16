package utils;

public class QuestionProvider {
    private static final String[] QUESTIONS = {
        "Как вас зовут?",
        "Сколько вам лет?",
        "Какое ваше любимое хобби?"
    };

    public String getQuestion(int index) {
        if (index < 0 || index >= QUESTIONS.length) {
            throw new IllegalArgumentException("Invalid question index: " + index);
        }
        return QUESTIONS[index];
    }

    public int getTotalQuestions() {
        return QUESTIONS.length;
    }
}