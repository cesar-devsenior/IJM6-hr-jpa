package com.devsenior.cdiaz.hr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.cdiaz.hr.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    
}
