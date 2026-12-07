
package com.employeedirectory.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employeedirectory.Entity.Employee;
import com.employeedirectory.Service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // Create Employee
    @PostMapping("/create")
    public ResponseEntity<Employee> createEmployee(
            @RequestBody Employee employee) {

        return new ResponseEntity<>(
                employeeService.createEmployee(employee),
                HttpStatus.CREATED
        );
    }

    // Get All Employees
    @GetMapping("/getAll")
    public ResponseEntity<List<Employee>> getAllEmployees() {

        return new ResponseEntity<>(
                employeeService.getAllEmployees(),
                HttpStatus.OK
        );
    }

    // Update Employee
    @PutMapping("/update")
    public ResponseEntity<Employee> updateEmployee(
            @RequestBody Employee employee) {

        return new ResponseEntity<>(
                employeeService.updateEmployee(employee),
                HttpStatus.OK
        );
    }
}
