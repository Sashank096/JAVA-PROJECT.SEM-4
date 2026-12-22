package edu.aditya.hr;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private final WorkforceService workforceService = new WorkforceService();

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        System.out.println("Employee Management & Workforce Intelligence System");
        System.out.println("Review 1 prototype | In-memory demonstration data");
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInteger("Choose an option: ");
            try {
                switch (choice) {
                    case 1:
                        addEmployee();
                        break;
                    case 2:
                        listEmployees();
                        break;
                    case 3:
                        searchEmployee();
                        break;
                    case 4:
                        updateEmployee();
                        break;
                    case 5:
                        deactivateEmployee();
                        break;
                    case 6:
                        recordAttendance();
                        break;
                    case 7:
                        listAttendance();
                        break;
                    case 8:
                        createLeaveRequest();
                        break;
                    case 9:
                        listLeaveRequests();
                        break;
                    case 10:
                        decideLeaveRequest();
                        break;
                    case 11:
                        printWorkforceSummary();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Thank you. Prototype closed.");
                        break;
                    default:
                        System.out.println("Please choose an option from 0 to 11.");
                        break;
                }
            } catch (IllegalArgumentException | IllegalStateException exception) {
                System.out.println("Operation could not be completed: " + exception.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1 Add employee | 2 List | 3 Search | 4 Update | 5 Deactivate");
        System.out.println("6 Record attendance | 7 Attendance history | 8 Apply leave");
        System.out.println("9 Leave requests | 10 Decide leave | 11 Summary | 0 Exit");
    }

    private void addEmployee() {
        Employee employee = workforceService.addEmployee(
                readRequired("Full name: "),
                readRequired("Department: "),
                readRequired("Job title: "),
                readRequired("Email: "));
        System.out.println("Employee added with ID " + employee.getId() + ".");
    }

    private void listEmployees() {
        Employee[] employees = workforceService.getActiveEmployees();
        if (employees.length == 0) {
            System.out.println("No active employees found.");
            return;
        }
        System.out.println("Active employees:");
        for (Employee employee : employees) {
            printEmployee(employee);
        }
    }

    private void searchEmployee() {
        Employee employee = workforceService.findEmployee(readRequired("Employee ID: "));
        if (employee == null) {
            System.out.println("Active employee was not found.");
            return;
        }
        printEmployee(employee);
    }

    private void updateEmployee() {
        String employeeId = readRequired("Employee ID to update: ");
        boolean updated = workforceService.updateEmployee(
                employeeId,
                readRequired("New full name: "),
                readRequired("New department: "),
                readRequired("New job title: "),
                readRequired("New email: "));
        System.out.println(updated ? "Employee details updated." : "Active employee was not found.");
    }

    private void deactivateEmployee() {
        boolean deactivated = workforceService.deactivateEmployee(readRequired("Employee ID to deactivate: "));
        System.out.println(deactivated
                ? "Employee deactivated. Historical records are retained."
                : "Active employee was not found.");
    }

    private void recordAttendance() {
        String employeeId = readRequired("Employee ID: ");
        LocalDate date = readDate("Date (YYYY-MM-DD): ");
        AttendanceRecord.Status status = readAttendanceStatus();
        AttendanceRecord record = workforceService.recordAttendance(employeeId, date, status);
        System.out.println("Attendance recorded: " + record.getEmployeeId() + " | "
                + record.getDate() + " | " + record.getStatus() + ".");
    }

    private void listAttendance() {
        AttendanceRecord[] records = workforceService.getAttendanceRecords();
        if (records.length == 0) {
            System.out.println("No attendance records found.");
            return;
        }
        System.out.println("Attendance history:");
        for (AttendanceRecord record : records) {
            System.out.println(record.getEmployeeId() + " | " + record.getDate() + " | " + record.getStatus());
        }
    }

    private void createLeaveRequest() {
        String employeeId = readRequired("Employee ID: ");
        LocalDate startDate = readDate("Start date (YYYY-MM-DD): ");
        LocalDate endDate = readDate("End date (YYYY-MM-DD): ");
        LeaveRequest request = workforceService.createLeaveRequest(
                employeeId, startDate, endDate, readRequired("Reason: "));
        System.out.println("Leave request " + request.getRequestId() + " submitted as " + request.getStatus() + ".");
    }

    private void listLeaveRequests() {
        LeaveRequest[] requests = workforceService.getLeaveRequests();
        if (requests.length == 0) {
            System.out.println("No leave requests found.");
            return;
        }
        System.out.println("Leave requests:");
        for (LeaveRequest request : requests) {
            System.out.println(request.getRequestId() + " | " + request.getEmployeeId() + " | "
                    + request.getStartDate() + " to " + request.getEndDate() + " | "
                    + request.getReason() + " | " + request.getStatus());
        }
    }

    private void decideLeaveRequest() {
        String requestId = readRequired("Leave request ID: ");
        int decision = readInteger("1 Approve | 2 Reject: ");
        LeaveRequest.Status status;
        if (decision == 1) {
            status = LeaveRequest.Status.APPROVED;
        } else if (decision == 2) {
            status = LeaveRequest.Status.REJECTED;
        } else {
            throw new IllegalArgumentException("Choose 1 to approve or 2 to reject.");
        }
        boolean decided = workforceService.decideLeaveRequest(requestId, status);
        System.out.println(decided ? "Leave request " + requestId + " marked " + status + "."
                : "Leave request was not found.");
    }

    private void printWorkforceSummary() {
        System.out.println("Workforce summary");
        System.out.println("Active employees: " + workforceService.getActiveEmployeeCount());
        System.out.println("Attendance records: " + workforceService.getAttendanceCount());
        System.out.println("Pending leave requests: " + workforceService.getPendingLeaveCount());
    }

    private void printEmployee(Employee employee) {
        System.out.println(employee.getId() + " | " + employee.getFullName() + " | "
                + employee.getDepartment() + " | " + employee.getJobTitle() + " | " + employee.getEmail());
    }

    private String readRequired(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This value cannot be empty.");
        }
    }

    private int readInteger(String prompt) {
        while (true) {
            String value = readRequired(prompt);
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Enter a whole number.");
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            String value = readRequired(prompt);
            try {
                return LocalDate.parse(value);
            } catch (DateTimeParseException exception) {
                System.out.println("Enter a valid date in YYYY-MM-DD format.");
            }
        }
    }

    private AttendanceRecord.Status readAttendanceStatus() {
        while (true) {
            String value = readRequired("Attendance (PRESENT/ABSENT): ");
            try {
                return AttendanceRecord.Status.valueOf(value.toUpperCase());
            } catch (IllegalArgumentException exception) {
                System.out.println("Enter PRESENT or ABSENT.");
            }
        }
    }
}
