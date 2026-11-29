package com.company.employee.service;

import com.company.employee.model.Employee;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class EmployeeService {

    private final Map<Long, Employee> employees =
            new LinkedHashMap<>();

    private final AtomicLong counter = new AtomicLong(0);

    public EmployeeService() {

        addEmployee(new Employee(
                null, "Rahul", "rahul@example.com",
                "IT", 50000
        ));

        addEmployee(new Employee(
                null, "Priya", "priya@example.com",
                "HR", 45000
        ));

        addEmployee(new Employee(
                null, "Arjun", "arjun@example.com",
                "Finance", 55000
        ));
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees.values());
    }

    public Employee getEmployeeById(Long id) {
        return employees.get(id);
    }

    public Employee addEmployee(Employee employee) {

        Long id = counter.incrementAndGet();

        employee.setId(id);

        employees.put(id, employee);

        return employee;
    }

    public Employee updateEmployee(Long id, Employee employee) {

        if (!employees.containsKey(id)) {
            return null;
        }

        employee.setId(id);

        employees.put(id, employee);

        return employee;
    }

    public boolean deleteEmployee(Long id) {

        return employees.remove(id) != null;
    }
}
