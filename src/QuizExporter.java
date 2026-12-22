import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class QuizExporter {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Path exportReportToFile(String fileName, String reportContent) throws IOException {
        Path outputPath = Path.of(fileName);
        Path parent = outputPath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        String header = "Generated at: " + LocalDateTime.now().format(FORMATTER) + "\n"
                + "========================================\n";
        Files.writeString(outputPath, header + reportContent + "\n", StandardCharsets.UTF_8);
        return outputPath;
    }

    public Path exportSummaryCsv(String fileName, int correctCount, int wrongCount, double accuracy, int highestPoints)
            throws IOException {
        Path outputPath = Path.of(fileName);
        Path parent = outputPath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        String csv = "timestamp,correct,wrong,accuracy_pct,highest_points\n"
                + LocalDateTime.now().format(FORMATTER) + ","
                + correctCount + ","
                + wrongCount + ","
                + String.format("%.2f", accuracy) + ","
                + highestPoints + "\n";

        Files.writeString(outputPath, csv, StandardCharsets.UTF_8);
        return outputPath;
    }
    public static void main(String[] args) throws IOException {
        QuizExporter exporter = new QuizExporter();
        Path file = exporter.exportReportToFile("report.txt", "Test report");
        System.out.println("Saved to: " + file.toAbsolutePath());
    }
}