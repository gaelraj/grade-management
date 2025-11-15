package com.gradebook;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Exam {
    private final int id;
    private final String title;
    private final Course course;
    private final LocalDate dateTime;
    private int weight;
    private Map<Student, Note> studentGrades;

    public Exam(int id, String title, Course course, LocalDate dateTime, int weight) {
        this.id = id;
        this.title = title;
        this.course = course;
        this.dateTime = dateTime;
        this.weight = weight;
        this.studentGrades = new HashMap<>();
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Course getCourse() {
        return course;
    }

    public LocalDate getDateTime() {
        return dateTime;
    }

    public int getWeight() {
        return weight;
    }

    public Map<Student, Note> getStudentGrades() {
        return studentGrades;
    }

    public void addStudentGrade(Student student, Note note) {
        studentGrades.put(student, note);
    }

    public Note getStudentGrade(Student student) {
        return studentGrades.get(student);
    }
}
