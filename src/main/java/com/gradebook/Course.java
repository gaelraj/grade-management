package com.gradebook;

public class Course {
    private final int id;
    private final Subject subject;
    private final int credit;
    private final Teacher teacher;

    public Course(int id, Subject subject, int credit, Teacher teacher) {
        this.id = id;
        this.subject = subject;
        this.credit = credit;
        this.teacher = teacher;
    }

    public int getId() {
        return id;
    }

    public Subject getSubject() {
        return subject;
    }

    public int getCredit() {
        return credit;
    }

    public Teacher getTeacher() {
        return teacher;
    }
}
