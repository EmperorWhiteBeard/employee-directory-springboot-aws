package com.employeedirectory.Service;

import java.util.List;

import com.employeedirectory.Entity.Employee;

public interface EmployeeService {

    Employee createEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Employee updateEmployee(Employee employee);
}