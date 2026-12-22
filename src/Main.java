import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QuestionBank bank = new QuestionBank();

        bank.addQuestion(new MultipleChoiceQuestion(
                1, "What is the capital of Iraq?", "Geography", "EASY", 10,
                List.of("Basra", "Baghdad", "Erbil", "Mosul"), 1
        ));

        bank.addQuestion(new TrueFalseQuestion(
                2, "Water boils at 100C at sea level.", "Science", "EASY", 5, true
        ));

        bank.addQuestion(new ShortAnswerQuestion(
                3, "Name the river that flows through Baghdad.", "Geography", "MEDIUM", 10,
                "Tigris"
        ));

        List<Question> quizQuestions = bank.getQuestions();
        QuizValidator validator = new QuizValidator();
        if (!validator.isValidQuestionBank(quizQuestions)) {
            System.out.println("Invalid or empty question bank.");
            return;
        }

        ScoreCalculator calculator = new ScoreCalculator();
        QuizEngine engine = new QuizEngine(quizQuestions, calculator);
        QuizSession session = new QuizSession(calculator);

        try (Scanner scanner = new Scanner(System.in)) {
            while (engine.hasNext()) {
                Question question = engine.nextQuestion();
                int qNum = session.nextQuestionNumber();

                System.out.println("\n--- Question " + qNum + " ---");
                System.out.println(question);
                System.out.println("Hint: " + validator.getValidationHint(question));
                System.out.print("Your answer: ");

                String rawAnswer = scanner.nextLine();
                String answer = validator.normalizeAnswer(rawAnswer);
                boolean validInput = validator.isValidAnswerForQuestion(question, answer);

                if (!validInput) {
                    System.out.println("Warning: Answer format looks unusual, grading as submitted.");
                }

                boolean isCorrect = engine.submitAnswer(question, answer);
                int pointsAwarded = isCorrect ? question.points() : 0;

                System.out.println(isCorrect ? "Correct!" : "Wrong!");
                session.recordAttempt(question, answer, isCorrect, pointsAwarded, validInput);
            }

            QuizResult result = session.finishSession(engine);
            String fullReport = session.buildFinalReport(result);

            System.out.println("\n" + fullReport);

            QuizExporter exporter = new QuizExporter();
            Path txtPath = exporter.exportReportToFile("reports/quiz_report.txt", fullReport);
            Path csvPath = exporter.exportSummaryCsv(
                    "reports/quiz_summary.csv",
                    (int) Math.round((session.getAccuracyPercentage() / 100.0) * quizQuestions.size()),
                    quizQuestions.size() - (int) Math.round((session.getAccuracyPercentage() / 100.0) * quizQuestions.size()),
                    session.getAccuracyPercentage(),
                    0
            );

            System.out.println("TXT Report saved to: " + txtPath.toAbsolutePath());
            System.out.println("CSV Summary saved to: " + csvPath.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Failed to export report: " + e.getMessage());
        }
    }
}