package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EmployeeServiceTest {

    @Test
    void shouldReturnEmployeeDetails() {

        Employee employee =
                new Employee(101, "Arun", "DevOps");

        EmployeeService service = new EmployeeService();

        String result = service.getEmployeeDetails(employee);

        assertEquals(
                "Employee ID: 101, Name: Arun, Department: DevOps",
                result
        );
    }
}
