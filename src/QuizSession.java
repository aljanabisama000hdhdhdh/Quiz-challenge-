import java.util.ArrayList;
import java.util.List;

public class QuizSession {
    private final long startTimeMillis;
    private final ScoreCalculator calculator;
    private final QuizReport report;
    private final List<Integer> pointsHistory = new ArrayList<>();

    private int currentQuestionNumber = 0;
    private int correctCount = 0;
    private int wrongCount = 0;
    private int skippedOrInvalidCount = 0;
    private int highestPoints = 0;

    public QuizSession(ScoreCalculator calculator) {
        this.calculator = calculator;
        this.startTimeMillis = System.currentTimeMillis();
        this.report = new QuizReport(null, calculator);
    }

    public int nextQuestionNumber() {
        currentQuestionNumber++;
        return currentQuestionNumber;
    }

    public void recordAttempt(Question question, String userAnswer, boolean isCorrect, int pointsAwarded, boolean wasValidInput) {
        if (!wasValidInput) {
            skippedOrInvalidCount++;
        }

        if (isCorrect) {
            correctCount++;
        } else {
            wrongCount++;
        }

        pointsHistory.add(pointsAwarded);
        if (pointsAwarded > highestPoints) {
            highestPoints = pointsAwarded;
        }

        AttemptRecord record = new AttemptRecord(
                currentQuestionNumber,
                question.getText(),
                userAnswer,
                isCorrect,
                pointsAwarded
        );
        report.addRecord(record);
    }

    public QuizResult finishSession(QuizEngine engine) {
        return engine.finish(startTimeMillis);
    }

    public double getAveragePointsPerQuestion() {
        if (pointsHistory.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int p : pointsHistory) {
            sum += p;
        }
        return (double) sum / pointsHistory.size();
    }

    public double getAccuracyPercentage() {
        int total = correctCount + wrongCount;
        if (total == 0) {
            return 0.0;
        }
        return (correctCount * 100.0) / total;
    }

    public String buildSessionStats() {
        long elapsedSeconds = Math.max(1L, (System.currentTimeMillis() - startTimeMillis) / 1000L);
        return "=== Session Analytics ===\n"
                + "Total Questions: " + (correctCount + wrongCount) + "\n"
                + "Correct: " + correctCount + " | Wrong: " + wrongCount + "\n"
                + "Flagged/Invalid Inputs: " + skippedOrInvalidCount + "\n"
                + "Highest Single Question Points: " + highestPoints + "\n"
                + String.format("Average Points / Question: %.2f%n", getAveragePointsPerQuestion())
                + String.format("Accuracy: %.1f%%%n", getAccuracyPercentage())
                + "Elapsed Time: " + elapsedSeconds + "s";
    }

    public String buildFinalReport(QuizResult result) {
        QuizReport finalReport = new QuizReport(result, calculator);
        for (AttemptRecord record : report.getRecords()) {
            finalReport.addRecord(record);
        }
        return finalReport.buildReport()
                + "\n" + result
                + "\n" + calculator.formatSummary(result)
                + "\n\n" + buildSessionStats();
    }
public static void main(String[] args) {
        System.out.println("QuizSession");
}
}
