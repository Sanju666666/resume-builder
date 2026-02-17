package com.resume.resumeapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.resume.resumeapp.entity.Skill;

@Repository   // Add this 🔥
public interface SkillRepository extends JpaRepository<Skill, Long> {

}
