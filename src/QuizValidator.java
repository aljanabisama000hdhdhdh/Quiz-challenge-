import java.util.List;

public class QuizValidator {

    public String normalizeAnswer(String rawAnswer) {
        if (rawAnswer == null) {
            return "";
        }
        return rawAnswer.trim().replaceAll("\\s+", " ");
    }

    public boolean isValidQuestionBank(List<Question> questions) {
        if (questions == null || questions.isEmpty()) {
            return false;
        }
        for (Question q : questions) {
            if (q == null) {
                return false;
            }
            if (q.getText() == null || q.getText().trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public boolean isValidAnswerForQuestion(Question question, String answer) {
        String normalized = normalizeAnswer(answer);
        if (normalized.isEmpty()) {
            return false;
        }

        if (question instanceof TrueFalseQuestion) {
            String lower = normalized.toLowerCase();
            return lower.equals("true") || lower.equals("false")
                    || lower.equals("yes") || lower.equals("no")
                    || lower.equals("t") || lower.equals("f");
        }

        if (question instanceof MultipleChoiceQuestion) {
            if (normalized.matches("\\d+")) {
                int choice = Integer.parseInt(normalized);
                return choice >= 1 && choice <= 4;
            }
            return true;
        }

        return true;
    }

    public String getValidationHint(Question question) {
        if (question instanceof TrueFalseQuestion) {
            return "Enter true/false (or yes/no).";
        }
        if (question instanceof MultipleChoiceQuestion) {
            return "Enter the option number or text.";
        }
        return "Enter a non-empty answer.";
    }
}