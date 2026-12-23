package model;

import java.io.Serializable;
import java.time.LocalDate;

public class StudyTask implements Serializable {
    private String id;
    private String subjectId;
    private String title;
    private LocalDate dueDate;
    private Priority priority;
    private double estimatedHours;
    private boolean completed;

    public StudyTask(
            String id,
            String subjectId,
            String title,
            LocalDate dueDate,
            Priority priority,
            double estimatedHours,
            boolean completed) {
        this.id = id;
        this.subjectId = subjectId;
        this.title = title;
        this.dueDate = dueDate;
        this.priority = priority;
        this.estimatedHours = estimatedHours;
        this.completed = completed;
    }

    public String getId() {
        return id;
    }

    public String getSubjectId() {
        return subjectId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public double getEstimatedHours() {
        return estimatedHours;
    }

    public void setEstimatedHours(double estimatedHours) {
        this.estimatedHours = estimatedHours;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
