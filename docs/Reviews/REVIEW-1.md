# Cornerstone Project - Review 1

## Project

**Employee Management & Workforce Intelligence System**

Java Programming (2501IT06), IV Semester, Academic Year 2026-27
Aditya University

## 1. Problem definition

Employee details, attendance, and leave requests can become difficult to maintain when they are handled through separate manual records. This project proposes a small, centralized application for organizing those basic HR activities and presenting a simple workforce summary.

## 2. Scope

### Included in the Review 1 prototype

- Add, list, search, update, and deactivate employee records.
- Record one attendance status per employee per date and view attendance history.
- Submit a leave request and approve or reject a pending request.
- Display counts for active employees, attendance records, and pending leave requests.
- Validate required text, email format, dates, employee IDs, and menu choices.

### Not included yet

- Permanent storage: prototype data is held in arrays and is cleared when the program exits.
- User accounts, permissions, payroll, leave-balance calculations, or a graphical interface.
- MySQL/JDBC, file persistence, and advanced reporting; these are planned for later reviews.

Employee deactivation is a logical delete so that the prototype can retain attendance and leave history.

## 3. Requirements

### Functional requirements

| ID | Requirement |
| --- | --- |
| FR-01 | Register an employee with a generated ID, name, department, job title, and email. |
| FR-02 | List active employees and search for an active employee by ID. |
| FR-03 | Update an active employee's details and deactivate an employee. |
| FR-04 | Record PRESENT or ABSENT attendance for an active employee and date. |
| FR-05 | Prevent a second attendance entry for the same employee on the same date. |
| FR-06 | Submit a leave request with a reason and valid inclusive start/end dates. |
| FR-07 | View leave requests and approve or reject a request that is still pending. |
| FR-08 | Show active employee, attendance, and pending leave request counts. |
| FR-09 | Reject missing required values and invalid menu, date, and email input with a clear message. |

### Non-functional requirements

| ID | Requirement |
| --- | --- |
| NFR-01 | Use a readable menu-driven console interface with clear operation feedback. |
| NFR-02 | Keep the prototype dependency-free and runnable with a JDK (Java 8 or later). |
| NFR-03 | Keep records in memory for this review; do not imply data survives application exit. |
| NFR-04 | Use encapsulated classes and bounded arrays so the initial design demonstrates Java fundamentals. |

## 4. Modules

| Module | Review 1 behaviour | Planned development |
| --- | --- | --- |
| Employee management | Add, list, search, update, and logically delete employees. | Later reviews can add persistent storage and expanded validation. |
| Attendance management | Record PRESENT/ABSENT once per employee per date and show history. | Add richer attendance rules and persistent history. |
| Leave management | Submit dated requests and decide pending requests. | Add leave balances, policies, and role-based approvals. |
| Workforce intelligence | Display basic active employee, attendance, and pending-request counts. | Add reports and analytics after the core modules mature. |
| Database management | Not part of this in-memory prototype. | Introduce MySQL and JDBC in Review 3. |

## 5. Class design

The diagram is available as a rendered Markdown page at [class-diagram.md](../design/class-diagram.md).

- `Main` owns the console interaction and delegates operations to `WorkforceService`.
- `WorkforceService` coordinates fixed-size arrays and the employee, attendance, and leave workflows.
- `Employee` stores employee details and active status.
- `AttendanceRecord` stores an employee ID, date, and attendance status.
- `LeaveRequest` stores an employee ID, date range, reason, and decision status.

The service generates IDs (`E001`, `L001`), validates references, and avoids duplicate attendance for a date. The array-backed design intentionally keeps the first prototype focused on classes, objects, constructors, methods, strings, arrays, loops, and conditionals rather than introducing a database or collections framework early.

## 6. Build and run

From the repository root in PowerShell:

```powershell
$build = Join-Path $env:TEMP "java-project-review1-build"
New-Item -ItemType Directory -Force $build | Out-Null
$sources = Get-ChildItem src\main\java -Filter *.java -Recurse | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d $build $sources tests\Review1SmokeTest.java
if ($LASTEXITCODE -ne 0) { throw "Compilation failed." }
java -cp $build edu.aditya.hr.Main
```

To run the focused smoke tests:

```powershell
java -ea -cp $build edu.aditya.hr.Review1SmokeTest
```

The scripted demo inputs are in [review-1-demo-input.txt](../../tests/review-1-demo-input.txt). The [demo image](../../reports/evidence/review-1-demo.png) shows selected output lines from a successful run; the [complete stdout transcript](../../reports/evidence/review-1-demo.txt) is also saved. These files are evidence of a prior run, not a substitute for running the program during a live demonstration.

## 7. Verification

The smoke test checks employee creation, case-insensitive lookup, update behaviour, duplicate attendance rejection, leave submission and approval, invalid date range and email rejection, employee deactivation, and retention of attendance history.

**Verification result:** `Review 1 smoke tests passed.`

**Test source:** [Review1SmokeTest.java](../../tests/Review1SmokeTest.java)
**Saved test output:** [review-1-tests.txt](../../reports/evidence/review-1-tests.txt)

## 8. Review 1 presentation sequence

1. State the problem: employee, attendance, and leave information is hard to keep consistent when managed separately.
2. Explain the scope and the deliberate limitation: the prototype is console-based and in-memory.
3. Walk through the class diagram and identify the responsibilities of the five classes.
4. Demonstrate adding an employee, recording attendance, submitting and approving leave, then viewing the summary.
5. Show the validation checks and smoke-test result.
6. Describe the next steps: collections and persistence in Review 2, then JDBC/MySQL in Review 3.

## 9. Review 1 checklist

- [x] Problem definition and scope documented.
- [x] Functional and non-functional requirements listed.
- [x] Modules and responsibilities identified.
- [x] Class diagram source included.
- [x] Java console prototype implemented.
- [x] Smoke tests and saved demonstration evidence included.
