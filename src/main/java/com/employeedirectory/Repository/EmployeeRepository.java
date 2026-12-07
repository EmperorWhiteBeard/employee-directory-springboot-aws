package com.employeedirectory.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employeedirectory.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}