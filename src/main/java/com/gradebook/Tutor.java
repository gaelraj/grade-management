package com.gradebook;

import java.time.LocalDate;

public class Tutor extends Person {
    private final String linkToStudent;

    public Tutor(int id, String lastName, String firstName, LocalDate birthDate, String email, String phone, String linkToStudent) {
        super(id, lastName, firstName, birthDate, email, phone);
        this.linkToStudent = linkToStudent;
    }
}
