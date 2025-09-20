package com.devsenior.cdiaz.hr.service;

import java.util.List;

import com.devsenior.cdiaz.hr.entity.Employee;

public interface ReportService {

    List<Employee> getAllEmployees();

    List<Employee> getEmployeesByDepartment(String department);

    List<Employee> getEmployeesByCountry(String id);
    
}
