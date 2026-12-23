package storage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import model.StudyTask;
import model.Subject;

public class PlannerData implements Serializable {
    private List<Subject> subjects;
    private List<StudyTask> tasks;

    public PlannerData() {
        this.subjects = new ArrayList<>();
        this.tasks = new ArrayList<>();
    }

    public PlannerData(List<Subject> subjects, List<StudyTask> tasks) {
        this.subjects = subjects != null ? subjects : new ArrayList<>();
        this.tasks = tasks != null ? tasks : new ArrayList<>();
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects != null ? subjects : new ArrayList<>();
    }

    public List<StudyTask> getTasks() {
        return tasks;
    }

    public void setTasks(List<StudyTask> tasks) {
        this.tasks = tasks != null ? tasks : new ArrayList<>();
    }
}
