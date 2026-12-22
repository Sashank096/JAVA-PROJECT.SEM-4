# Review 1 Class Diagram

```mermaid
classDiagram
    class Main {
        -Scanner scanner
        -WorkforceService workforceService
        +main(String[] args)
        -run()
    }

    class WorkforceService {
        -Employee[] employees
        -AttendanceRecord[] attendanceRecords
        -LeaveRequest[] leaveRequests
        +addEmployee(...)
        +findEmployee(String employeeId)
        +updateEmployee(...)
        +deactivateEmployee(String employeeId)
        +recordAttendance(...)
        +createLeaveRequest(...)
        +decideLeaveRequest(...)
    }

    class Employee {
        -String id
        -String fullName
        -String department
        -String jobTitle
        -String email
        -boolean active
        +updateDetails(...)
        +isActive()
    }

    class AttendanceRecord {
        -String employeeId
        -LocalDate date
        -Status status
    }

    class LeaveRequest {
        -String requestId
        -String employeeId
        -LocalDate startDate
        -LocalDate endDate
        -String reason
        -Status status
        +decide(Status decision)
    }

    Main --> WorkforceService : delegates console actions
    WorkforceService "1" o-- "0..100" Employee : stores
    WorkforceService "1" o-- "0..1000" AttendanceRecord : stores
    WorkforceService "1" o-- "0..500" LeaveRequest : stores
    AttendanceRecord ..> Employee : employeeId reference
    LeaveRequest ..> Employee : employeeId reference

    note for AttendanceRecord "Status: PRESENT, ABSENT"
    note for LeaveRequest "Status: PENDING, APPROVED, REJECTED"
```
