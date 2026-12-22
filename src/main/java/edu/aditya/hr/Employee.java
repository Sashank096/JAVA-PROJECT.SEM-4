package edu.aditya.hr;

public class Employee {
    private final String id;
    private String fullName;
    private String department;
    private String jobTitle;
    private String email;
    private boolean active;

    public Employee(String id, String fullName, String department, String jobTitle, String email) {
        this.id = requireText(id, "Employee ID");
        updateDetails(fullName, department, jobTitle, email);
        this.active = true;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getDepartment() {
        return department;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return active;
    }

    public void updateDetails(String fullName, String department, String jobTitle, String email) {
        String validatedName = requireText(fullName, "Name");
        String validatedDepartment = requireText(department, "Department");
        String validatedJobTitle = requireText(jobTitle, "Job title");
        String validatedEmail = requireText(email, "Email");
        int atIndex = validatedEmail.indexOf('@');
        if (atIndex <= 0 || atIndex != validatedEmail.lastIndexOf('@')
                || validatedEmail.indexOf('.', atIndex) < atIndex + 2
                || validatedEmail.endsWith(".")) {
            throw new IllegalArgumentException("Enter a valid email address.");
        }

        this.fullName = validatedName;
        this.department = validatedDepartment;
        this.jobTitle = validatedJobTitle;
        this.email = validatedEmail;
    }

    void deactivate() {
        active = false;
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }
}
