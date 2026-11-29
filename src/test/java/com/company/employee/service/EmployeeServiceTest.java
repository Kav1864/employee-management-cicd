package com.company.employee.service;

import com.company.employee.model.Employee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        employeeService = new EmployeeService();
    }

    @Test
    void shouldReturnAllEmployees() {

        assertEquals(
                3,
                employeeService.getAllEmployees().size()
        );
    }

    @Test
    void shouldAddEmployee() {

        Employee employee = new Employee(
                null,
                "Kavya",
                "kavya@example.com",
                "Engineering",
                60000
        );

        Employee created =
                employeeService.addEmployee(employee);

        assertNotNull(created.getId());
        assertEquals("Kavya", created.getName());
    }

    @Test
    void shouldDeleteEmployee() {

        assertTrue(employeeService.deleteEmployee(1L));

        assertNull(employeeService.getEmployeeById(1L));
    }

    @Test
    void shouldReturnNullForInvalidEmployee() {

        assertNull(employeeService.getEmployeeById(100L));
    }
}
