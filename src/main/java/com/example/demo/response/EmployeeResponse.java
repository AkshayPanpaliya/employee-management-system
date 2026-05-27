package com.example.demo.response;

public class EmployeeResponse {

    private int id;
    private String name;
    private String email;
    private String age;
    private String department;
    private Double salary;
    private String status;
    private String joiningDate;

    public EmployeeResponse(
            int id,
            String name,
            String email,
            String age,
            String department,
            Double salary,
            String status,
            String joiningDate
    ) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.department = department;
        this.salary = salary;
        this.status = status;
        this.joiningDate = joiningDate;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public Double getSalary() {
        return salary;
    }

    public String getStatus() {
        return status;
    }

    public String getJoiningDate() {
        return joiningDate;
    }
}