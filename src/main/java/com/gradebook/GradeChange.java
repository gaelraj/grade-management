package com.gradebook;

import java.time.Instant;

public class GradeChange {
    private Instant dateTime;
    private double newValue;
    private String reason;

    public GradeChange(double newValue, String reason) {
        this.dateTime = Instant.now();
        this.newValue = newValue;
        this.reason = reason;
    }

    public Instant getDateTime() {
        return dateTime;
    }

    public double getNewValue() {
        return newValue;
    }

    public String getReason() {
        return reason;
    }
}
