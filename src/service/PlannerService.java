package service;

import exception.StorageException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import model.Module;
import model.Priority;
import model.StudyTask;
import model.Subject;
import storage.FileStorageService;
import storage.PlannerData;

public class PlannerService {
    private final FileStorageService storageService;
    private final List<Subject> subjects;
    private final List<StudyTask> tasks;

    public PlannerService(FileStorageService storageService) {
        this.storageService = storageService;
        this.subjects = new ArrayList<>();
        this.tasks = new ArrayList<>();
    }

    public Subject addSubject(String name, LocalDate examDate) {
        Subject subject = new Subject(UUID.randomUUID().toString(), name, examDate);
        subjects.add(subject);
        return subject;
    }

    public boolean deleteSubject(String subjectId) {
        tasks.removeIf(t -> t.getSubjectId().equals(subjectId));
        return subjects.removeIf(s -> s.getId().equals(subjectId));
    }

    public Module addModule(String subjectId, String title) {
        Subject subject = findSubjectById(subjectId);
        if (subject == null) {
            return null;
        }
        Module module = new Module(UUID.randomUUID().toString(), title, false);
        subject.addModule(module);
        return module;
    }

    public StudyTask addTask(
            String subjectId,
            String title,
            LocalDate dueDate,
            Priority priority,
            double estimatedHours) {
        StudyTask task = new StudyTask(
                UUID.randomUUID().toString(),
                subjectId,
                title,
                dueDate,
                priority,
                estimatedHours,
                false);
        tasks.add(task);
        return task;
    }

    public boolean deleteTask(String taskId) {
        return tasks.removeIf(t -> t.getId().equals(taskId));
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public List<StudyTask> getTasks() {
        return tasks;
    }

    public Subject findSubjectById(String subjectId) {
        return subjects.stream()
                .filter(s -> s.getId().equals(subjectId))
                .findFirst()
                .orElse(null);
    }

    public List<StudyTask> generateDailyPlan(LocalDate referenceDate, double maxHours) {
        List<StudyTask> pending = tasks.stream()
                .filter(t -> !t.isCompleted())
                .sorted(Comparator
                        .comparing(StudyTask::getDueDate)
                        .thenComparing((StudyTask t) -> t.getPriority().getWeight(), Comparator.reverseOrder()))
                .collect(Collectors.toList());

        List<StudyTask> plan = new ArrayList<>();
        double usedHours = 0.0;
        for (StudyTask task : pending) {
            if (usedHours + task.getEstimatedHours() <= maxHours || plan.isEmpty()) {
                plan.add(task);
                usedHours += task.getEstimatedHours();
            }
        }
        return plan;
    }

    public void saveToDisk() throws StorageException {
        storageService.save(new PlannerData(subjects, tasks));
    }

    public void loadFromDisk() throws StorageException {
        PlannerData data = storageService.load();
        subjects.clear();
        tasks.clear();
        subjects.addAll(data.getSubjects());
        tasks.addAll(data.getTasks());
    }
}
