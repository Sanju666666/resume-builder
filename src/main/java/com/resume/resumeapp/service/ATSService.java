package com.resume.resumeapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.resume.resumeapp.entity.Education;
import com.resume.resumeapp.entity.Profile;
import com.resume.resumeapp.entity.Project;
import com.resume.resumeapp.entity.Skill;

@Service
public class ATSService {

    // ================= SCORE =================

    public int calculateScore(Profile profile,
                              List<Education> eduList,
                              List<Project> projectList,
                              List<Skill> skillList) {

        int score = 0;

        if (profile != null && profile.getSummary() != null
                && !profile.getSummary().isEmpty()) {
            score += 20;
        }

        if (!eduList.isEmpty()) {
            score += 20;
        }

        if (!projectList.isEmpty()) {
            score += 30;
        }

        if (!skillList.isEmpty()) {
            score += 30;
        }

        return score; // Total = 100
    }

    // ================= SUGGESTIONS =================

    public List<String> getSuggestions(Profile profile,
                                       List<Education> eduList,
                                       List<Project> projectList,
                                       List<Skill> skillList) {

        List<String> tips = new ArrayList<>();

        if (profile == null || profile.getSummary() == null
                || profile.getSummary().isEmpty()) {

            tips.add("Add a strong professional summary");
        }

        if (eduList.isEmpty()) {
            tips.add("Add education details");
        }

        if (projectList.isEmpty()) {
            tips.add("Add at least 2 projects");
        }

        if (skillList.size() < 3) {
            tips.add("Add more technical skills");
        }

        tips.add("Customize resume keywords as per job description");

        return tips;
    }
}
