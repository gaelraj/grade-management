package com.gradebook;

import java.time.LocalDate;

public class Teacher extends Person {
    private final Speciality speciality;
    public Teacher(int id, String lastName, String firstName, LocalDate birthDate, String email, String phone, Speciality speciality) {
        super(id, lastName, firstName, birthDate, email, phone);
        this.speciality = speciality;
    }
}
