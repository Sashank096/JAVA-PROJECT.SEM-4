package edu.aditya.hr;

import java.time.LocalDate;

public class LeaveRequest {
    public enum Status {
        PENDING,
        APPROVED,
        REJECTED
    }

    private final String requestId;
    private final String employeeId;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final String reason;
    private Status status;

    public LeaveRequest(String requestId, String employeeId, LocalDate startDate, LocalDate endDate, String reason) {
        if (requestId == null || requestId.trim().isEmpty()
                || employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Request ID and employee ID are required.");
        }
        if (startDate == null || endDate == null || endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Leave end date must be on or after the start date.");
        }
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("Leave reason cannot be empty.");
        }
        this.requestId = requestId.trim();
        this.employeeId = employeeId.trim();
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason.trim();
        this.status = Status.PENDING;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getReason() {
        return reason;
    }

    public Status getStatus() {
        return status;
    }

    void decide(Status decision) {
        if (status != Status.PENDING) {
            throw new IllegalStateException("Only pending requests can be decided.");
        }
        if (decision != Status.APPROVED && decision != Status.REJECTED) {
            throw new IllegalArgumentException("A request can only be approved or rejected.");
        }
        status = decision;
    }
}
