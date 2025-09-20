package com.devsenior.cdiaz.hr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.cdiaz.hr.entity.Region;

public interface RegionRepository extends JpaRepository<Region, Integer> { 
    
}
