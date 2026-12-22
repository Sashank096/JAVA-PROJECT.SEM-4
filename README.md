# Employee Management & Workforce Intelligence System

**A Java-Based Employee Management and Workforce Intelligence
Application**

------------------------------------------------------------------------

## 📌 Project Overview

The **Employee Management & Workforce Intelligence System** is a
Java-based application designed to simplify and organize employee
management and Human Resource (HR) operations.

The system aims to provide a centralized platform for managing employee
information, tracking attendance, processing leave requests and
analyzing workforce data.

The project is developed as part of the **Java Programming (Course Code:
2501IT06)** Cornerstone Project for the IV Semester, Academic Year
2026--27, at Aditya University.

The application will progressively implement Java programming concepts,
including Object-Oriented Programming (OOP), inheritance, interfaces,
collections, file handling, exception handling, multithreading and JDBC
database connectivity.

## 🎯 Problem Statement

Managing employee records, attendance, leave applications and workforce
information manually can be time-consuming and difficult to maintain.

Organizations require an organized system to store employee information,
monitor attendance, manage leave requests and generate useful workforce
reports.

This project aims to address these challenges by developing a Java-based
Employee Management and Workforce Intelligence System that simplifies HR
operations through structured data management and automated processing.

## 🎯 Project Objectives

-   Develop a centralized employee information management system.
-   Implement employee registration, searching, updating and deletion.
-   Maintain employee attendance records.
-   Manage employee leave applications and approval processes.
-   Generate workforce statistics and reports.
-   Apply Java Object-Oriented Programming concepts.
-   Integrate MySQL database operations using JDBC.
-   Improve data organization, accuracy and accessibility.

## 🧩 Proposed Modules

  -----------------------------------------------------------------------
  Module                              Description
  ----------------------------------- -----------------------------------
  Employee Management                 Add, view, search, update and
                                      delete employee records.

  Attendance Management               Record and monitor employee
                                      attendance.

  Leave Management                    Manage leave applications,
                                      approvals and leave balances.

  Workforce Intelligence              Generate employee statistics and
                                      workforce reports.

  Database Management                 Store and retrieve application data
                                      using MySQL and JDBC.
  -----------------------------------------------------------------------

## 🛠️ Technology Stack

  Technology                Purpose
  ------------------------- -------------------------------------------
  Java                      Core application development
  VS Code / IntelliJ IDEA   Development environment
  MySQL                     Database management
  JDBC                      Database connectivity
  Git & GitHub              Version control and project collaboration

## 📚 Java Concepts Covered

The project will progressively implement concepts from the five units of
the Java Programming course.

-   Classes and Objects
-   Constructors and Methods
-   Arrays and Strings
-   Inheritance and Polymorphism
-   Abstract Classes and Interfaces
-   Packages and Collections
-   File Handling
-   Exception Handling
-   Multithreading
-   JDBC and CRUD Operations

## 📅 Cornerstone Project Review Plan

The project is developed and evaluated through three progressive
reviews, carrying 10 marks each.

### Review 1 -- Problem Definition, Requirements and Initial Prototype

**Scheduled:** 28 December 2026 -- 31 December 2026

Focus areas: - Problem statement and project scope. - Functional and
non-functional requirements. - Module identification and planning. -
Java class design and class diagram. - Initial working console
prototype. - Application of Unit I and Unit II concepts.

Expected deliverables: - Problem statement and scope documentation. -
Requirements specification. - Module descriptions. - Class diagram. -
Working Java console prototype.

### Review 2 -- Core Implementation

**Scheduled:** 08 February 2027 -- 12 February 2027

Focus areas: - Object-Oriented Programming. - Inheritance, interfaces
and abstract classes. - Package-based project organization. - Java
Collections Framework. - File handling and data persistence.

Expected deliverables: - Package-structured source code. - Working core
modules. - Demonstration and progress report. - GitHub version-control
history.

### Review 3 -- Final Integration and Demonstration

**Scheduled:** 22 March 2027 -- 26 March 2027

Focus areas: - JDBC database connectivity. - MySQL integration and CRUD
operations. - Exception handling. - Multithreading where applicable. -
Application testing and validation.

Expected deliverables: - Complete working application. - Database schema
and SQL scripts. - Test cases and results. - Final project report. -
Final application demonstration.

## 📂 Project Structure

The Review 1 prototype uses a small Java package structure and keeps its
design report, tests, and demonstration evidence alongside the source.

```text
Employee-Management-Workforce-Intelligence/
├── README.md
├── docs/
│   ├── Reviews/REVIEW-1.md
│   └── design/class-diagram.md
├── src/main/java/edu/aditya/hr/
│   ├── Main.java
│   ├── Employee.java
│   ├── AttendanceRecord.java
│   ├── LeaveRequest.java
│   └── WorkforceService.java
├── tests/
│   ├── Review1SmokeTest.java
│   └── review-1-demo-input.txt
└── reports/evidence/
    ├── review-1-demo.png
    ├── review-1-demo.txt
    └── review-1-tests.txt
```

## ▶️ Run the Review 1 Prototype

Requires a JDK (Java 8 or later). From the repository root in PowerShell:

```powershell
$build = Join-Path $env:TEMP "java-project-review1-build"
New-Item -ItemType Directory -Force $build | Out-Null
$sources = Get-ChildItem src\main\java -Filter *.java -Recurse | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d $build $sources tests\Review1SmokeTest.java
if ($LASTEXITCODE -ne 0) { throw "Compilation failed." }
java -cp $build edu.aditya.hr.Main
```

Run the focused checks after compiling:

```powershell
java -ea -cp $build edu.aditya.hr.Review1SmokeTest
```

The current prototype stores records in memory only. Data is reset when the
program exits; database connectivity and persistence are later-review work.

## 📄 Review 1 Materials

- [Review 1 report, requirements, scope, and presentation checklist](docs/Reviews/REVIEW-1.md)
- [Rendered class diagram](docs/design/class-diagram.md)
- [Smoke test source](tests/Review1SmokeTest.java)
- [Scripted demonstration inputs](tests/review-1-demo-input.txt)
- [Saved demonstration transcript](reports/evidence/review-1-demo.txt)
- [Saved smoke-test result](reports/evidence/review-1-tests.txt)

The following image shows output from a successful run of the prototype:

![Review 1 console demonstration](reports/evidence/review-1-demo.png)

## 🚀 Project Development Approach

The application will initially be developed as a menu-driven Java
console application.

Development will proceed incrementally, beginning with employee
management functionality and gradually incorporating additional HR
modules, OOP concepts, file handling and database integration.

The initial prototype will use Java fundamentals, while MySQL and JDBC
will be integrated during the final development stage.

## 🎓 Academic Information

-   **University:** Aditya University
-   **Course:** Java Programming
-   **Course Code:** 2501IT06
-   **Semester:** IV Semester
-   **Academic Year:** 2026--27
-   **Project Type:** Cornerstone Project

## 📌 Current Development Status

**Current Stage: Cornerstone Review 1 -- Initial prototype implemented**

The problem definition, scope, requirements, module plan, class design,
and menu-driven Java console prototype are documented in the Review 1
report. The prototype supports in-memory employee, attendance, and leave
workflows and has a focused smoke test.

Records are not yet persisted. Collections and file storage are planned
for Review 2; MySQL/JDBC integration is planned for Review 3.

------------------------------------------------------------------------

**Developed as part of the Java Programming Cornerstone Project --
Aditya University.**
