package com.gradebook;

import java.time.LocalDate;

public abstract class Person {
    private final int id;
    private final String lastName;
    private final String firstName;
    private final LocalDate birthDate;
    private final String email;
    private final String phone;

    public Person(int id, String lastName, String firstName, LocalDate birthDate, String email, String phone) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.email = email;
        this.phone = phone;
    }
}
