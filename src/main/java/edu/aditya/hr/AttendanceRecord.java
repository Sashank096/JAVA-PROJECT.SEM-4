package edu.aditya.hr;

import java.time.LocalDate;

public class AttendanceRecord {
    public enum Status {
        PRESENT,
        ABSENT
    }

    private final String employeeId;
    private final LocalDate date;
    private final Status status;

    public AttendanceRecord(String employeeId, LocalDate date, Status status) {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID cannot be empty.");
        }
        if (date == null || status == null) {
            throw new IllegalArgumentException("Attendance date and status are required.");
        }
        this.employeeId = employeeId.trim();
        this.date = date;
        this.status = status;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public LocalDate getDate() {
        return date;
    }

    public Status getStatus() {
        return status;
    }
}
