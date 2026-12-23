package util;

public class ProgressReport {
    private final String subjectName;
    private final double syllabusCompletionPct;
    private final double averageScorePct;
    private final String standing;
    private final boolean needsAttention;

    public ProgressReport(
            String subjectName,
            double syllabusCompletionPct,
            double averageScorePct,
            String standing,
            boolean needsAttention) {
        this.subjectName = subjectName;
        this.syllabusCompletionPct = syllabusCompletionPct;
        this.averageScorePct = averageScorePct;
        this.standing = standing;
        this.needsAttention = needsAttention;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public double getSyllabusCompletionPct() {
        return syllabusCompletionPct;
    }

    public double getAverageScorePct() {
        return averageScorePct;
    }

    public String getStanding() {
        return standing;
    }

    public boolean isNeedsAttention() {
        return needsAttention;
    }

    public static String determineStanding(double scorePct) {
        if (scorePct >= 90.0) return "Distinction";
        if (scorePct >= 75.0) return "Strong";
        if (scorePct >= 60.0) return "On Track";
        if (scorePct >= 40.0) return "Needs Revision";
        return "At Risk";
    }
}