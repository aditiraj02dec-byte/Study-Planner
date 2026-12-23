package service;

import exception.InvalidMarksException;
import exception.InvalidWeightException;
import java.util.List;

public class AnalyticsService {

    /**
     * Calculates syllabus completion percentage from module completion flags.
     * Returns 0.0 if the list is null or empty.
     */
    public double calculateSyllabusCompletion(List<Boolean> moduleCompleted) {
        if (moduleCompleted == null || moduleCompleted.isEmpty()) {
            return 0.0;
        }

        long completedCount = moduleCompleted.stream()
                .filter(Boolean::booleanValue)
                .count();

        return (completedCount * 100.0) / moduleCompleted.size();
    }

    /**
     * Calculates unweighted average marks percentage.
     * Validates that each score is within [0, maxMarks] and maxMarks > 0.
     */
    public double calculateUnweightedAverage(List<Double> scores, double maxMarks)
            throws InvalidMarksException {
        if (maxMarks <= 0) {
            throw new InvalidMarksException("Max marks must be greater than 0.");
        }
        if (scores == null || scores.isEmpty()) {
            return 0.0;
        }

        double totalPercentage = 0.0;
        for (Double score : scores) {
            if (score == null || score < 0 || score > maxMarks) {
                throw new InvalidMarksException(
                        "Invalid score: " + score + " (expected 0 to " + maxMarks + ")."
                );
            }
            totalPercentage += (score / maxMarks) * 100.0;
        }

        return totalPercentage / scores.size();
    }

    /**
     * Calculates weighted percentage (e.g., quizzes, internals, lab, final).
     * Expects weights to sum to 100.0 (within a small tolerance).
     */
    public double calculateWeightedScore(List<Double> percentages, List<Double> weights)
            throws InvalidMarksException, InvalidWeightException {
        if (percentages == null || weights == null || percentages.size() != weights.size()) {
            throw new InvalidWeightException("Scores and weights must be non-null and equal in size.");
        }
        if (percentages.isEmpty()) {
            return 0.0;
        }

        double weightSum = 0.0;
        double weightedTotal = 0.0;

        for (int i = 0; i < weights.size(); i++) {
            double weight = weights.get(i);
            double pct = percentages.get(i);

            if (weight < 0) {
                throw new InvalidWeightException("Weight cannot be negative: " + weight);
            }
            if (pct < 0 || pct > 100) {
                throw new InvalidMarksException("Percentage out of range [0, 100]: " + pct);
            }

            weightSum += weight;
            weightedTotal += pct * weight;
        }

        if (Math.abs(weightSum - 100.0) > 0.01) {
            throw new InvalidWeightException("Weights must sum to 100. Current sum: " + weightSum);
        }

        return weightedTotal / 100.0;
    }
}