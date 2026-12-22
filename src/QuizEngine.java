
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizEngine {
    private final List<Question> questions;
    private final ScoreCalculator calculator;
    private final int totalPoints;

    private int currentIndex = 0;
    private int correctCount = 0;
    private int earnedPoints = 0;

    public QuizEngine(List<Question> questions) {
        this(questions, new ScoreCalculator());
    }

    public QuizEngine(List<Question> questions, ScoreCalculator calculator) {
        this.questions = (questions == null) ? new ArrayList<>() : new ArrayList<>(questions);
        this.calculator = (calculator == null) ? new ScoreCalculator() : calculator;
        this.totalPoints = this.calculator.calculateTotalPoints(this.questions);
    }

    public void shuffle() {
        Collections.shuffle(questions);
        reset();
    }

    public void reset() {
        currentIndex = 0;
        correctCount = 0;
        earnedPoints = 0;
    }

    public boolean hasNext() {
        return currentIndex < questions.size();
    }

    public Question nextQuestion() {
        if (!hasNext()) return null;
        return questions.get(currentIndex++);
    }

    public boolean submitAnswer(Question question, String userAnswer) {
        if (question == null) return false;
        boolean ok = question.isCorrect(userAnswer);
        if (ok) {
            correctCount++;
            earnedPoints += question.getBasePoints();
        }
        return ok;
    }

    public QuizResult finish(long startTimeMillis) {
        long elapsed = System.currentTimeMillis() - startTimeMillis;
        return new QuizResult(
                questions.size(),
                correctCount,
                totalPoints,
                earnedPoints,
                elapsed
        );
    }
}