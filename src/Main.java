import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Question> quiz = new ArrayList<>();

        quiz.add(new MultipleChoiceQuestion(
                1, "What is the capital of Iraq?", "Geography", "EASY", 10,
                List.of("Basra", "Baghdad", "Erbil", "Mosul"), 1
        ));

        quiz.add(new TrueFalseQuestion(
                2, "Water boils at 100C at sea level.", "Science", "EASY", 5, true
        ));

        quiz.add(new ShortAnswerQuestion(
                3, "Name the river that flows through Baghdad.", "Geography", "MEDIUM", 10,
                "Tigris"
        ));

        for (Question q : quiz) {
            System.out.println(q);
        }
        System.out.println("MCQ (B): " + quiz.get(0).isCorrect("b"));
        System.out.println("TF (true): " + quiz.get(1).isCorrect("TRUE"));
        System.out.println("Short (  tigris  ): " + quiz.get(2).isCorrect("  tigris  "));
    }
}