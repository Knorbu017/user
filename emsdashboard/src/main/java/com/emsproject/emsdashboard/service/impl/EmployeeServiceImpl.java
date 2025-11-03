package com.emsproject.emsdashboard.service.impl;

import com.emsproject.emsdashboard.dto.EmployeeDto;
import com.emsproject.emsdashboard.entity.Employee;
import com.emsproject.emsdashboard.mapper.EmployeeMapper;
import com.emsproject.emsdashboard.repository.EmployeeRepository;
import com.emsproject.emsdashboard.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;
    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);
        return  EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

}
