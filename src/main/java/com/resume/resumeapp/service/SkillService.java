package com.resume.resumeapp.service;

import java.util.List;

import com.resume.resumeapp.entity.Skill;

public interface SkillService {

    Skill saveSkill(Skill skill);

    List<Skill> getAllSkills();   // ✅ ADD THIS
}
