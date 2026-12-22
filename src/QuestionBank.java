import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuestionBank {
    private final List<Question> questions = new ArrayList<>();

    public void addQuestion(Question question) {
        if (question != null) {
            questions.add(question);
        }
    }

    public void addAll(List<Question> items) {
        if (items == null) return;
        for (Question q : items) {
            addQuestion(q);
        }
    }

    public List<Question> getQuestions() {
        return new ArrayList<>(questions);
    }

    public List<Question> shuffledCopy() {
        List<Question> copy = new ArrayList<>(questions);
        Collections.shuffle(copy);
        return copy;
    }

    public int size() {
        return questions.size();
    }
}