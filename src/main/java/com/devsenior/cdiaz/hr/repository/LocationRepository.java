package com.devsenior.cdiaz.hr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.cdiaz.hr.entity.Location;

public interface LocationRepository extends JpaRepository<Location, Integer> {
    
}
