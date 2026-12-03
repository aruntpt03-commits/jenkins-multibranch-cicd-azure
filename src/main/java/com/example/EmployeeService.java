package com.example;

public class EmployeeService {

    public String getEmployeeDetails(Employee employee) {
        return "Employee ID: " + employee.getId()
                + ", Name: " + employee.getName()
                + ", Department: " + employee.getDepartment();
    }
}
