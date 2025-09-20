package com.devsenior.cdiaz.hr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.cdiaz.hr.entity.Job;

public interface JobRepository extends JpaRepository<Job, Integer> {

}
