package com.gradebook;

import org.junit.Test;

import java.time.Instant;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class SchoolServiceTest {

    @Test
    public void getExamGrade() {
        SchoolService schoolService = new SchoolService();
        Course course = new Course(1, Subject.PROG2,6,null);
        Student student = new Student(1, "Alice", "Rak", LocalDate.of(1990, 1, 1),
                "alice@mail.com", "0123456789", "K2", null);
        Exam exam = new Exam(1, "Final PROG2", course,LocalDate.now(),3);
        Note note = new Note(15);
        exam.addStudentGrade(student,note);
        schoolService.addExam(exam);
        double grade = schoolService.getExamGrade(exam,student, Instant.now());
        assertEquals(15,grade);
    }

    @Test
    public void getCourseGrade() {
        SchoolService schoolService = new SchoolService();
        Course course = new Course(1, Subject.PROG2,6,null);
        Student student = new Student(1, "Alice", "Rak", LocalDate.of(1990, 1, 1),
                "alice@mail.com", "0123456789", "K2", null);
        Exam exam = new Exam(1, "PROG2", course,LocalDate.now(),2);
        Exam exam2 = new Exam(2, "Final PROG2", course,LocalDate.now(),3);
        Note note = new Note(10);
        Note note2 = new Note(15);
        exam.addStudentGrade(student,note);
        exam2.addStudentGrade(student,note2);
        schoolService.addExam(exam);
        schoolService.addExam(exam2);
        double grade = schoolService.getCourseGrade(course,student,Instant.now());
        assertEquals(13,grade);
    }
}