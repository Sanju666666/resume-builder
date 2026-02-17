package com.resume.resumeapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resume.resumeapp.entity.Project;
import com.resume.resumeapp.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository repo;

    @Override
    public Project saveProject(Project project) {
        return repo.save(project);
    }

    @Override
    public List<Project> getAllProjects() {
        return repo.findAll();
    }
}
