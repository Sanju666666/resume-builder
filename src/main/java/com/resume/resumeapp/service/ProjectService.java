package com.resume.resumeapp.service;

import java.util.List;

import com.resume.resumeapp.entity.Project;

public interface ProjectService {

    Project saveProject(Project project);

    List<Project> getAllProjects();
}
