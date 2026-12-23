package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Subject implements Serializable {
    private String id;
    private String name;
    private LocalDate examDate;
    private List<Module> modules;
    private List<Double> marks;

    public Subject(String id, String name, LocalDate examDate) {
        this.id = id;
        this.name = name;
        this.examDate = examDate;
        this.modules = new ArrayList<>();
        this.marks = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public void setExamDate(LocalDate examDate) {
        this.examDate = examDate;
    }

    public List<Module> getModules() {
        return modules;
    }

    public List<Double> getMarks() {
        return marks;
    }

    public void addModule(Module module) {
        this.modules.add(module);
    }

    public void addMark(double mark) {
        this.marks.add(mark);
    }
}
