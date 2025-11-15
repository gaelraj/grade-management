package com.gradebook;

import java.time.LocalDate;

public class Student extends Person {
    private final String groupe;
    private final Tutor tutor;

    public Student(int id, String lastName, String firstName, LocalDate birthDate, String email, String phone, String groupe, Tutor tutor) {
        super(id, lastName, firstName, birthDate, email, phone);
        this.groupe = groupe;
        this.tutor = tutor;
    }

    public String getGroupe() {
        return groupe;
    }

    public Tutor getTutor() {
        return tutor;
    }
}
