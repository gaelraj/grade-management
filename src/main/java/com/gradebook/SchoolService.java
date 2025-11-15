package com.gradebook;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class SchoolService {
    private List<Student> students;
    private List<Exam> exams;
    private List<Course> courses;

    public SchoolService() {
        this.students = new ArrayList<>();
        this.exams = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public void addStudent(Student student) {
        this.students.add(student);
    }
    public void addExam(Exam exam) {
        this.exams.add(exam);
    }
    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Exam> getExams() {
        return exams;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public double getExamGrade(Exam exam, Student student, Instant instant) {
        for (Exam exam1 : exams) {
            if (exam1.equals(exam)) {
                Note note = exam1.getStudentGrade(student);
                if (note == null) {
                    throw new IllegalArgumentException("no grade found for student " + student);
                }
                return note.getValueAt(instant);
            }
        }
        throw new IllegalArgumentException("Exam not found");
    }

    public double getCourseGrade(Course course, Student student, Instant instant) {
        double result = 0;
        int totalWeight = 0;
        for (Exam exam : exams) {
            Course examCourse  =  exam.getCourse();
            if (examCourse.equals(course)) {
                Note note = exam.getStudentGrade(student);
                if (note != null) {
                    totalWeight += exam.getWeight();
                    result += note.getValueAt(instant) * exam.getWeight();
                }
            }
        }
        if (totalWeight == 0) return 0;
        return result / totalWeight;
    }

}
