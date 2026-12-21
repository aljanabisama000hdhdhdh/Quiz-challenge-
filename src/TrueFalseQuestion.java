public class TrueFalseQuestion extends Question {
    private boolean correctAnswer;

    public TrueFalseQuestion(int id, String text, String category, String difficulty,
                             int basePoints, boolean correctAnswer) {
        super(id, text, category, difficulty, basePoints);
        this.correctAnswer = correctAnswer;
    }

    public boolean isCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(boolean correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    @Override
    public boolean isCorrect(String answer) {
        if (answer == null || answer.isBlank()) {
            return false;
        }
        String cleaned = answer.trim().toLowerCase();

        if (cleaned.equals("true") || cleaned.equals("t") || cleaned.equals("yes") || cleaned.equals("صح")) {
            return correctAnswer;
        }
        if (cleaned.equals("false")||cleaned.equals("f")|| cleaned.equals("no")){
            return !correctAnswer;
        }
        return false;
    }

    @Override
    public int points() {
        return getBasePoints();
    }

    @Override
    public String getType() {
        return "TF";
    }

    @Override
    public int timeLimitSeconds() {
        return 15;
    }

    @Override
    public String toString() {
        return super.toString() + " (True/False)";
    }
}