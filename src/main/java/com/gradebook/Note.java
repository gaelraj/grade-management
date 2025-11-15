package com.gradebook;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Note {
    private double value;
    private List<GradeChange> history;

    public Note() {
        this.value = 0.0;
        this.history = new ArrayList<>();
    }
    public Note(double value) {
        this.value = value;
        this.history = new ArrayList<>();
    }

    public void changeValue(double newValue ,String reason) {
        this.value = newValue;
        this.history.add(new GradeChange(newValue,reason));
    }

    public double getValue() {
        return value;
    }

    public List<GradeChange> getHistory() {
        return history;
    }

    public double getValueAt(Instant instant) {
        double result = this.value;
        for (GradeChange change: history) {
            if (change.getDateTime().isAfter(instant)) {
                break;
            }
            result = change.getNewValue();
        }
        return result;
    }
}
