package com.resume.resumeapp.service;

import java.util.List;

import com.resume.resumeapp.entity.Education;

public interface EducationService {

    void saveEducation(Education education);

    List<Education> getAllEducation();

    Education getEducationById(Long id);

    void deleteEducation(Long id);
}
