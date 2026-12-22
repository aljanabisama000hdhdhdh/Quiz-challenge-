import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
// Quiz Challenge - main class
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

        ScoreCalculator calculator = new ScoreCalculator();
        QuizEngine engine = new QuizEngine(quiz, calculator);

        Scanner scanner = new Scanner(System.in);
        long startTime = System.currentTimeMillis();

        int questionNumber = 1;
        while (engine.hasNext()) {
            Question q = engine.nextQuestion();
            System.out.println("\n--- Question " + (questionNumber++) + " ---");
            System.out.println(q);
            System.out.print("Your answer: ");

            String answer = scanner.nextLine();
            boolean isCorrect = engine.submitAnswer(q, answer);
            System.out.println(isCorrect ? "Correct!" : "Wrong!");
        }

        QuizResult result = engine.finish(startTime);
        System.out.println("\n=== Summary ===");
        System.out.println(calculator.formatSummary(result));

        scanner.close();
    }
}