import java.util.ArrayList;
import java.util.List;

public class QuizReport {
    private final QuizResult result;
    private final ScoreCalculator calculator;
    private final List<AttemptRecord> records = new ArrayList<>();

    public QuizReport(QuizResult result, ScoreCalculator calculator) {
        this.result = result;
        this.calculator = calculator;
    }

    public void addRecord(AttemptRecord record) {
        records.add(record);
    }

    public List<AttemptRecord> getRecords() {
        return new ArrayList<>(records);
    }

    public String buildReport() {
        StringBuilder text = new StringBuilder("=== Quiz Report ===\n");
        int total = 0;
        for (AttemptRecord r : records) {
            text.append("Q").append(r.getQuestionNumber())
                    .append(": ").append(r.getUserAnswer())
                    .append(r.isCorrect() ? " (Correct)" : " (Wrong)")
                    .append("\n");
            total += r.getPointsAwarded();
        }
        text.append("Total points: ").append(total);
        return text.toString();
    }
}