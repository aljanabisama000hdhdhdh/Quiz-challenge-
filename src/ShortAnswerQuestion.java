public class ShortAnswerQuestion extends Question {
    private String expectedAnswer;

    public ShortAnswerQuestion(int id, String text, String category, String difficulty,
                               int basePoints, String expectedAnswer) {
        super(id, text, category, difficulty, basePoints);
        setExpectedAnswer(expectedAnswer);
    }

    public String getExpectedAnswer() {
        return expectedAnswer;
    }

    public void setExpectedAnswer(String expectedAnswer) {
        if (expectedAnswer == null || expectedAnswer.isBlank()) {
            throw new IllegalArgumentException("Expected answer cannot be empty.");
        }
        this.expectedAnswer = normalize(expectedAnswer);
    }

    private String normalize(String input) {
        return input.trim().replaceAll("\\s+", " ").toLowerCase();
    }

    @Override
    public boolean isCorrect(String answer) {
        if (answer == null || answer.isBlank()) {
            return false;
        }
        return normalize(answer).equals(expectedAnswer);
    }

    @Override
    public int points() {
        return getBasePoints() + 2;
    }

    @Override
    public String getType() {
        return "SHORT";
    }

    @Override
    public int timeLimitSeconds() {
        return 25;
    }

    @Override
    public String toString() {
        return super.toString() + " (Short Answer)";
    }
}