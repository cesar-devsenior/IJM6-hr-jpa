package com.devsenior.cdiaz.hr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.cdiaz.hr.entity.Country;

public interface CountryRepository extends JpaRepository<Country, String> {

}
