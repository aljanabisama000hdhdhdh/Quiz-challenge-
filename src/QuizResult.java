public class QuizResult {
    private final int totalQuestions;
    private final int correctAnswers;
    private final int totalPoints;
    private final int earnedPoints;
    private final long elapsedMillis;

    public QuizResult(
            int totalQuestions,
            int correctAnswers,
            int totalPoints,
            int earnedPoints,
            long elapsedMillis
    ) {
        this.totalQuestions = Math.max(0, totalQuestions);
        this.correctAnswers = Math.max(0, Math.min(correctAnswers, this.totalQuestions));
        this.totalPoints = Math.max(0, totalPoints);
        this.earnedPoints = Math.max(0, earnedPoints);
        this.elapsedMillis = Math.max(0L, elapsedMillis);
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public int getEarnedPoints() {
        return earnedPoints;
    }

    public long getElapsedMillis() {
        return elapsedMillis;
    }

    public long getElapsedSeconds() {
        return elapsedMillis / 1000L;
    }

    @Override
    public String toString() {
        return String.format(
                "Result: %d/%d correct | Points: %d/%d | Time: %ds",
                correctAnswers, totalQuestions, earnedPoints, totalPoints, getElapsedSeconds()
        );
    }
}