package com.resume.resumeapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resume.resumeapp.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}
