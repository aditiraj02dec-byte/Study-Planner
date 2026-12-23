package util;

import exception.InvalidMarksException;
import exception.InvalidWeightException;
import java.nio.file.Path;
import java.util.List;
import service.AnalyticsService;

public class AnalyticsSmokeTest {
    public static void main(String[] args) throws Exception {
        AnalyticsService analytics = new AnalyticsService();
        ReportFormatter formatter = new ReportFormatter();

        double mathSyllabus = analytics.calculateSyllabusCompletion(List.of(true, true, false, false));
        double mathAvg = analytics.calculateUnweightedAverage(List.of(18.0, 20.0, 17.0), 20.0);
        double mathWeighted = analytics.calculateWeightedScore(
                List.of(88.0, 92.0, 84.0),
                List.of(20.0, 30.0, 50.0)
        );

        double emptySyllabus = analytics.calculateSyllabusCompletion(List.of());

        List<ProgressReport> reports = List.of(
                new ProgressReport(
                        "Mathematics",
                        mathSyllabus,
                        mathAvg,
                        ProgressReport.determineStanding(mathAvg),
                        mathSyllabus < 50.0 || mathAvg < 60.0
                ),
                new ProgressReport(
                        "OS Lab",
                        emptySyllabus,
                        0.0,
                        "No Data",
                        true
                )
        );

        System.out.println("Weighted Math Score: " + String.format("%.2f%%", mathWeighted));
        System.out.println(formatter.formatSummary(reports));

        Path csvPath = Path.of("reports", "progress_report.csv");
        formatter.exportCsv(reports, csvPath);
        System.out.println("Exported CSV to: " + csvPath.toAbsolutePath());

        boolean threwMarks = false;
        try {
            analytics.calculateUnweightedAverage(List.of(-2.0), 20.0);
        } catch (InvalidMarksException expected) {
            threwMarks = true;
        }
        if (!threwMarks) {
            throw new AssertionError("Expected InvalidMarksException");
        }

        boolean threwWeight = false;
        try {
            analytics.calculateWeightedScore(List.of(80.0), List.of(50.0));
        } catch (InvalidWeightException expected) {
            threwWeight = true;
        }
        if (!threwWeight) {
            throw new AssertionError("Expected InvalidWeightException");
        }

        System.out.println("Exception checks passed.");
    }
}