
import java.util.List;

public class ScoreCalculator {

    public int calculateTotalPoints(List<Question> questions) {
        if (questions == null) return 0;
        int sum = 0;
        for (Question q : questions) {
            if (q != null) {
                sum += q.getBasePoints();
            }
        }
        return sum;
    }

    public double calculateAccuracyPercentage(int correctAnswers, int totalQuestions) {
        if (totalQuestions <= 0) return 0.0;
        return (correctAnswers * 100.0) / totalQuestions;
    }

    public double calculatePointsPercentage(QuizResult result) {
        if (result == null || result.getTotalPoints() <= 0) return 0.0;
        return (result.getEarnedPoints() * 100.0) / result.getTotalPoints();
    }

    public String getGrade(QuizResult result) {
        double pct = calculatePointsPercentage(result);
        if (pct >= 90) return "A (Excellent)";
        if (pct >= 75) return "B (Very Good)";
        if (pct >= 60) return "C (Good)";
        if (pct >= 50) return "D (Pass)";
        return "F (Needs Practice)";
    }

    public String formatSummary(QuizResult result) {
        if (result == null) return "No result";
        return String.format(
                "%s | Accuracy: %.1f%% | Score Ratio: %.1f%% | Grade: %s",
                result,
                calculateAccuracyPercentage(result.getCorrectAnswers(), result.getTotalQuestions()),
                calculatePointsPercentage(result),
                getGrade(result)
        );
    }
}
