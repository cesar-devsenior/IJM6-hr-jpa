package com.devsenior.cdiaz.hr.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.cdiaz.hr.entity.Employee;
import com.devsenior.cdiaz.hr.service.ReportService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestParam;



@RequiredArgsConstructor
@RestController
@RequestMapping("/api/hr/reports")
public class ReportController {
    
    private final ReportService reportService;

    @GetMapping("/employees")
    public List<Employee> getAllEmployees(){
        return reportService.getAllEmployees();
    }

    @GetMapping("/employees/department")
    public List<Employee> getEmployeesByDepartment(@RequestParam String id) {
        return reportService.getEmployeesByDepartment(id);
    }

    @GetMapping("/employees/country")
    public List<Employee> getEmployeesByCountry(@RequestParam String id) {
        return reportService.getEmployeesByCountry(id);
    }
    

}
