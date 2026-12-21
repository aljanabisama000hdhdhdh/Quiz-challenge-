import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MultipleChoiceQuestion extends Question {
    private final List<String> options;
    private int correctOptionIndex;

    public MultipleChoiceQuestion(int id, String text, String category, String difficulty,
                                  int basePoints, List<String> options, int correctOptionIndex) {
        super(id, text, category, difficulty, basePoints);
        if (options == null || options.size() < 2) {
            throw new IllegalArgumentException("At least 2 options are required.");
        }
        this.options = new ArrayList<>();
        for (String opt : options) {
            if (opt == null || opt.isBlank()) {
                throw new IllegalArgumentException("Option cannot be empty.");
            }
            this.options.add(opt.trim());
        }
        setCorrectOptionIndex(correctOptionIndex);
    }

    public List<String> getOptions() {
        return Collections.unmodifiableList(options);
    }

    public int getCorrectOptionIndex() {
        return correctOptionIndex;
    }

    public void setCorrectOptionIndex(int index) {
        if (index < 0 || index >= options.size()) {
            throw new IllegalArgumentException("Invalid correct option index.");
        }
        this.correctOptionIndex = index;
    }

    @Override
    public boolean isCorrect(String answer) {
        if (answer == null || answer.isBlank()) {
            return false;
        }
        String cleaned = answer.trim().toUpperCase();

        if (cleaned.length() == 1 && cleaned.charAt(0) >= 'A' && cleaned.charAt(0) < 'A' + options.size()) {
            int idx = cleaned.charAt(0) - 'A';
            return idx == correctOptionIndex;
        }
        try {
            int num = Integer.parseInt(cleaned) - 1;
            return num == correctOptionIndex;
        } catch (NumberFormatException e) {
            return options.get(correctOptionIndex).equalsIgnoreCase(cleaned);
        }
    }

    @Override
    public int points() {
        return getBasePoints();
    }

    @Override
    public String getType() {
        return "MCQ";
    }

    @Override
    public int timeLimitSeconds() {
        return 30;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString() + "\n");
        for (int i = 0; i < options.size(); i++) {
            char label = (char) ('A' + i);
            sb.append("  ").append(label).append(". ").append(options.get(i)).append("\n");
        }
        return sb.toString().trim();
    }
}