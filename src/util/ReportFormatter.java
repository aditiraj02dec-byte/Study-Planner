package util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public class ReportFormatter {

    public String formatSummary(List<ProgressReport> reports) {
        if (reports == null || reports.isEmpty()) {
            return "No progress reports available.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append(String.format(
                Locale.US,
                "%-20s %10s %10s %-16s %-10s%n",
                "Subject", "Syllabus%", "Avg%", "Standing", "Attention"
        ));
        sb.append("-".repeat(70)).append(System.lineSeparator());

        for (ProgressReport r : reports) {
            sb.append(String.format(
                    Locale.US,
                    "%-20s %9.1f%% %9.1f%% %-16s %-10s%n",
                    truncate(r.getSubjectName(), 20),
                    r.getSyllabusCompletionPct(),
                    r.getAverageScorePct(),
                    r.getStanding(),
                    r.isNeedsAttention() ? "YES" : "No"
            ));
        }

        return sb.toString();
    }

    public void exportCsv(List<ProgressReport> reports, Path outputPath) throws IOException {
        StringBuilder csv = new StringBuilder();
        csv.append("Subject,SyllabusCompletionPct,AverageScorePct,Standing,NeedsAttention\n");

        if (reports != null) {
            for (ProgressReport r : reports) {
                csv.append(escapeCsv(r.getSubjectName())).append(',')
                   .append(String.format(Locale.US, "%.2f", r.getSyllabusCompletionPct())).append(',')
                   .append(String.format(Locale.US, "%.2f", r.getAverageScorePct())).append(',')
                   .append(escapeCsv(r.getStanding())).append(',')
                   .append(r.isNeedsAttention()).append('\n');
            }
        }

        if (outputPath.getParent() != null) {
            Files.createDirectories(outputPath.getParent());
        }
        Files.writeString(outputPath, csv.toString(), StandardCharsets.UTF_8);
    }

    private String escapeCsv(String value) {
        if (value == null) {
            return "\"\"";
        }
        String escaped = value.replace("\"", "\"\"");
        return "\"" + escaped + "\"";
    }

    private String truncate(String value, int maxLen) {
        if (value == null) {
            return "";
        }
        return value.length() <= maxLen ? value : value.substring(0, maxLen - 3) + "...";
    }
}