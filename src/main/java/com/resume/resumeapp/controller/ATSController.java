package com.resume.resumeapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.resume.resumeapp.entity.Education;
import com.resume.resumeapp.entity.Profile;
import com.resume.resumeapp.entity.Project;
import com.resume.resumeapp.entity.Skill;
import com.resume.resumeapp.entity.User;
import com.resume.resumeapp.service.ATSService;
import com.resume.resumeapp.service.EducationService;
import com.resume.resumeapp.service.ProfileService;
import com.resume.resumeapp.service.ProjectService;
import com.resume.resumeapp.service.SkillService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ATSController {

    @Autowired
    private ProfileService profileService;

    @Autowired
    private EducationService educationService;

    @Autowired
    private ProjectService projectService;

    @Autowired
    private SkillService skillService;

    @Autowired
    private ATSService atsService;


    // ================= ANALYZE JD =================

    @PostMapping("/analyze-jd")
    public String analyzeJD(@RequestParam("jdText") String jdText,
                            Model model,
                            HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login";
        }

        // Get Profile
        Profile profile = null;

        if (!profileService.getAllProfiles().isEmpty()) {
            profile = profileService.getAllProfiles().get(0);
        }

        List<Education> educationList = educationService.getAllEducation();
        List<Project> projectList = projectService.getAllProjects();
        List<Skill> skillList = skillService.getAllSkills();

        // ATS Score
        int score = atsService.calculateScore(
                profile,
                educationList,
                projectList,
                skillList
        );

        // Suggestions
        List<String> suggestions = atsService.getSuggestions(
                profile,
                educationList,
                projectList,
                skillList
        );

        // Send to UI
        model.addAttribute("user", user);
        model.addAttribute("profile", profile);
        model.addAttribute("educationList", educationList);
        model.addAttribute("projectList", projectList);
        model.addAttribute("skillList", skillList);

        model.addAttribute("atsScore", score);
        model.addAttribute("suggestions", suggestions);

        return "resume";
    }

}
