package com.resume.resumeapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resume.resumeapp.entity.Education;

public interface EducationRepository extends JpaRepository<Education, Long> {

}
