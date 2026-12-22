public class AttemptRecord {
    private final int questionNumber;
    private final String questionSummary;
    private final String userAnswer;
    private final boolean correct;
    private final int pointsAwarded;

    public AttemptRecord(
            int questionNumber,
            String questionSummary,
            String userAnswer,
            boolean correct,
            int pointsAwarded
    ) {
        this.questionNumber = questionNumber;
        this.questionSummary = (questionSummary == null) ? "" : questionSummary;
        this.userAnswer = (userAnswer == null) ? "" : userAnswer;
        this.correct = correct;
        this.pointsAwarded = Math.max(0, pointsAwarded);
    }

    public int getQuestionNumber() {
        return questionNumber;
    }

    public String getQuestionSummary() {
        return questionSummary;
    }

    public String getUserAnswer() {
        return userAnswer;
    }

    public boolean isCorrect() {
        return correct;
    }

    public int getPointsAwarded() {
        return pointsAwarded;
    }

    @Override
    public String toString() {
        return String.format(
                "Q%d [%s] answer='%s' | +%d pts | %s",
                questionNumber,
                correct ? "CORRECT" : "WRONG",
                userAnswer,
                pointsAwarded,
                questionSummary
        );
    }
}
