package edu.aditya.hr;

import java.time.LocalDate;

public class Review1SmokeTest {
    public static void main(String[] args) {
        WorkforceService service = new WorkforceService();
        Employee employee = service.addEmployee("Asha Rao", "Engineering", "Developer", "asha@example.com");
        check("E001".equals(employee.getId()), "employee receives an ID");
        check(service.getActiveEmployeeCount() == 1, "active employee count");
        check(service.findEmployee("e001") == employee, "ID search is case-insensitive");

        check(service.updateEmployee("E001", "Asha R.", "Engineering", "Senior Developer", "asha.r@example.com"),
                "employee update succeeds");
        check("Asha R.".equals(service.findEmployee("E001").getFullName()), "updated employee details are visible");
        check(!service.updateEmployee("E999", "No One", "None", "None", "nobody@example.com"),
                "unknown employee cannot be updated");

        LocalDate workDate = LocalDate.of(2026, 12, 22);
        service.recordAttendance("E001", workDate, AttendanceRecord.Status.PRESENT);
        check(service.getAttendanceCount() == 1, "attendance is recorded");
        expectIllegalState(() -> service.recordAttendance("E001", workDate, AttendanceRecord.Status.ABSENT),
                "duplicate attendance is rejected");

        LeaveRequest request = service.createLeaveRequest(
                "E001", LocalDate.of(2026, 12, 29), LocalDate.of(2026, 12, 30), "Family event");
        check(request.getStatus() == LeaveRequest.Status.PENDING, "new leave request is pending");
        check(service.getPendingLeaveCount() == 1, "pending leave count");
        check(service.decideLeaveRequest("L001", LeaveRequest.Status.APPROVED), "leave request can be approved");
        check(service.getPendingLeaveCount() == 0, "approved request is no longer pending");
        expectIllegalState(() -> service.decideLeaveRequest("L001", LeaveRequest.Status.REJECTED),
                "a decided leave request cannot be decided again");

        expectIllegalArgument(
                () -> service.createLeaveRequest(
                        "E001", LocalDate.of(2026, 12, 31), LocalDate.of(2026, 12, 30), "Invalid date range"),
                "leave end date cannot precede start date");
        expectIllegalArgument(
                () -> service.addEmployee("Bad Email", "Engineering", "Developer", "not-an-email"),
                "invalid email is rejected");

        check(service.deactivateEmployee("E001"), "employee can be deactivated");
        check(service.findEmployee("E001") == null, "deactivated employee is not active/searchable");
        check(service.getActiveEmployeeCount() == 0, "deactivation updates active employee count");
        check(service.getAttendanceRecords().length == 1, "deactivation preserves historical attendance");
        System.out.println("Review 1 smoke tests passed.");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError("Failed: " + description);
        }
    }

    private static void expectIllegalArgument(Runnable action, String description) {
        try {
            action.run();
        } catch (IllegalArgumentException exception) {
            return;
        }
        throw new AssertionError("Expected IllegalArgumentException: " + description);
    }

    private static void expectIllegalState(Runnable action, String description) {
        try {
            action.run();
        } catch (IllegalStateException exception) {
            return;
        }
        throw new AssertionError("Expected IllegalStateException: " + description);
    }
}
