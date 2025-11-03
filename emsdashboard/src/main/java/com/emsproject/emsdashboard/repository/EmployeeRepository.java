package com.emsproject.emsdashboard.repository;

import com.emsproject.emsdashboard.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
