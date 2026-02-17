package com.resume.resumeapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resume.resumeapp.entity.Skill;
import com.resume.resumeapp.repository.SkillRepository;


@Service   // VERY IMPORTANT 🔥
public class SkillServiceImpl implements SkillService {

    @Autowired
    private SkillRepository repo;

    @Override
    public Skill saveSkill(Skill skill) {
        return repo.save(skill);
    }
    @Override
public List<Skill> getAllSkills() {
    return repo.findAll();
}

}
