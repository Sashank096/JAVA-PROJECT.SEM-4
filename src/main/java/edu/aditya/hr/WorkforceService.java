package edu.aditya.hr;

import java.time.LocalDate;
import java.util.Arrays;

public class WorkforceService {
    private static final int MAX_EMPLOYEES = 100;
    private static final int MAX_ATTENDANCE_RECORDS = 1000;
    private static final int MAX_LEAVE_REQUESTS = 500;

    private final Employee[] employees = new Employee[MAX_EMPLOYEES];
    private final AttendanceRecord[] attendanceRecords = new AttendanceRecord[MAX_ATTENDANCE_RECORDS];
    private final LeaveRequest[] leaveRequests = new LeaveRequest[MAX_LEAVE_REQUESTS];
    private int employeeCount;
    private int attendanceCount;
    private int leaveRequestCount;
    private int nextEmployeeId = 1;
    private int nextLeaveRequestId = 1;

    public Employee addEmployee(String fullName, String department, String jobTitle, String email) {
        if (employeeCount == employees.length) {
            throw new IllegalStateException("Employee capacity has been reached.");
        }
        String id = String.format("E%03d", nextEmployeeId);
        Employee employee = new Employee(id, fullName, department, jobTitle, email);
        employees[employeeCount] = employee;
        employeeCount++;
        nextEmployeeId++;
        return employee;
    }

    public Employee[] getActiveEmployees() {
        Employee[] activeEmployees = new Employee[getActiveEmployeeCount()];
        int index = 0;
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].isActive()) {
                activeEmployees[index] = employees[i];
                index++;
            }
        }
        return activeEmployees;
    }

    public Employee findEmployee(String employeeId) {
        if (employeeId == null) {
            return null;
        }
        for (int i = 0; i < employeeCount; i++) {
            Employee employee = employees[i];
            if (employee.isActive() && employee.getId().equalsIgnoreCase(employeeId.trim())) {
                return employee;
            }
        }
        return null;
    }

    public boolean updateEmployee(String employeeId, String fullName, String department, String jobTitle, String email) {
        Employee employee = findEmployee(employeeId);
        if (employee == null) {
            return false;
        }
        employee.updateDetails(fullName, department, jobTitle, email);
        return true;
    }

    public boolean deactivateEmployee(String employeeId) {
        Employee employee = findEmployee(employeeId);
        if (employee == null) {
            return false;
        }
        employee.deactivate();
        return true;
    }

    public AttendanceRecord recordAttendance(String employeeId, LocalDate date, AttendanceRecord.Status status) {
        if (findEmployee(employeeId) == null) {
            throw new IllegalArgumentException("Active employee was not found.");
        }
        if (date == null || status == null) {
            throw new IllegalArgumentException("Attendance date and status are required.");
        }
        if (attendanceCount == attendanceRecords.length) {
            throw new IllegalStateException("Attendance record capacity has been reached.");
        }
        for (int i = 0; i < attendanceCount; i++) {
            AttendanceRecord record = attendanceRecords[i];
            if (record.getEmployeeId().equalsIgnoreCase(employeeId.trim()) && record.getDate().equals(date)) {
                throw new IllegalStateException("Attendance has already been recorded for this employee and date.");
            }
        }
        AttendanceRecord record = new AttendanceRecord(employeeId, date, status);
        attendanceRecords[attendanceCount] = record;
        attendanceCount++;
        return record;
    }

    public AttendanceRecord[] getAttendanceRecords() {
        return Arrays.copyOf(attendanceRecords, attendanceCount);
    }

    public LeaveRequest createLeaveRequest(String employeeId, LocalDate startDate, LocalDate endDate, String reason) {
        if (findEmployee(employeeId) == null) {
            throw new IllegalArgumentException("Active employee was not found.");
        }
        if (leaveRequestCount == leaveRequests.length) {
            throw new IllegalStateException("Leave request capacity has been reached.");
        }
        String requestId = String.format("L%03d", nextLeaveRequestId);
        LeaveRequest request = new LeaveRequest(requestId, employeeId, startDate, endDate, reason);
        leaveRequests[leaveRequestCount] = request;
        leaveRequestCount++;
        nextLeaveRequestId++;
        return request;
    }

    public LeaveRequest[] getLeaveRequests() {
        return Arrays.copyOf(leaveRequests, leaveRequestCount);
    }

    public boolean decideLeaveRequest(String requestId, LeaveRequest.Status decision) {
        LeaveRequest request = findLeaveRequest(requestId);
        if (request == null) {
            return false;
        }
        request.decide(decision);
        return true;
    }

    public int getActiveEmployeeCount() {
        int count = 0;
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].isActive()) {
                count++;
            }
        }
        return count;
    }

    public int getAttendanceCount() {
        return attendanceCount;
    }

    public int getPendingLeaveCount() {
        int count = 0;
        for (int i = 0; i < leaveRequestCount; i++) {
            if (leaveRequests[i].getStatus() == LeaveRequest.Status.PENDING) {
                count++;
            }
        }
        return count;
    }

    private LeaveRequest findLeaveRequest(String requestId) {
        if (requestId == null) {
            return null;
        }
        for (int i = 0; i < leaveRequestCount; i++) {
            if (leaveRequests[i].getRequestId().equalsIgnoreCase(requestId.trim())) {
                return leaveRequests[i];
            }
        }
        return null;
    }
}
