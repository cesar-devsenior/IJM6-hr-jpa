package com.devsenior.cdiaz.hr.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.cdiaz.hr.entity.Employee;
import com.devsenior.cdiaz.hr.repository.EmployeeRepository;
import com.devsenior.cdiaz.hr.service.ReportService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ReportServiceImpl implements ReportService {
    
    private final EmployeeRepository employeeRepository;

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.findAllByDepartmentId(Integer.valueOf(department));
    }

    @Override
    public List<Employee> getEmployeesByCountry(String id) {
        // return employeeRepository.findAllByDepartmentLocationCountryId(id);
        return employeeRepository.findAllByCountryId(id);
    }
}
