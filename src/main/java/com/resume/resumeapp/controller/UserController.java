package com.resume.resumeapp.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.resume.resumeapp.entity.Education;
import com.resume.resumeapp.entity.Profile;
import com.resume.resumeapp.entity.Project;
import com.resume.resumeapp.entity.ResumeHistory;
import com.resume.resumeapp.entity.Skill;
import com.resume.resumeapp.entity.User;
import com.resume.resumeapp.service.ATSService;
import com.resume.resumeapp.service.EducationService;
import com.resume.resumeapp.service.ProfileService;
import com.resume.resumeapp.service.ProjectService;
import com.resume.resumeapp.service.ResumeHistoryService;
import com.resume.resumeapp.service.ResumePDFService;
import com.resume.resumeapp.service.SkillService;
import com.resume.resumeapp.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

    // ================= SERVICES =================

    @Autowired private UserService userService;
    @Autowired private ProfileService profileService;
    @Autowired private EducationService educationService;
    @Autowired private SkillService skillService;
    @Autowired private ProjectService projectService;
    @Autowired private ResumePDFService pdfService;
    @Autowired private ATSService atsService;
    @Autowired private ResumeHistoryService historyService;

    // ================= HOME =================

    @GetMapping("/")
    public String home() {
        return "login";
    }

    // ================= REGISTER =================

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String saveUser(User user) {
        userService.saveUser(user);
        return "success";
    }

    // ================= LOGIN =================

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            Model model,
                            HttpSession session) {

        User user = userService.login(email, password);

        if (user != null) {
            session.setAttribute("loggedUser", user);
            return "redirect:/dashboard";
        } else {
            model.addAttribute("error", "Invalid Email or Password");
            return "login";
        }
    }

    // ================= DASHBOARD =================

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null)
            return "redirect:/login";

        model.addAttribute("user", user);
        return "dashboard";
    }

    // ================= PROFILE =================

    @GetMapping("/profile")
    public String profilePage(Model model) {
        model.addAttribute("profile", new Profile());
        return "profile";
    }

    @PostMapping("/profile")
    public String saveProfile(Profile profile) {
        profileService.saveProfile(profile);
        return "redirect:/dashboard";
    }

    // ================= EDUCATION =================

    @GetMapping("/education")
    public String educationPage(Model model) {
        model.addAttribute("education", new Education());
        return "education";
    }

    @PostMapping("/education")
    public String saveEducation(Education education) {
        educationService.saveEducation(education);
        return "redirect:/dashboard";
    }

    // ================= SKILLS =================

    @GetMapping("/skills")
    public String skillsPage(Model model) {
        model.addAttribute("skill", new Skill());
        return "skills";
    }

    @PostMapping("/skills")
    public String saveSkill(Skill skill) {
        skillService.saveSkill(skill);
        return "redirect:/dashboard";
    }

    // ================= PROJECTS =================

    @GetMapping("/projects")
    public String projectsPage(Model model) {
        model.addAttribute("project", new Project());
        return "projects";
    }

    @PostMapping("/projects")
    public String saveProject(Project project) {
        projectService.saveProject(project);
        return "redirect:/dashboard";
    }

    // ================= VIEW RESUME =================

  @GetMapping("/resume")
public String showResume(Model model, HttpSession session) {

    User user = (User) session.getAttribute("loggedUser");

    if (user == null) {
        return "redirect:/login";
    }

    Profile profile = profileService.getLatestProfile();
    if (profile == null) {
        profile = new Profile();
    }

    List<Education> educationList = educationService.getAllEducation();
    List<Project> projectList = projectService.getAllProjects();
    List<Skill> skillList = skillService.getAllSkills();

    model.addAttribute("user", user);
    model.addAttribute("profile", profile);
    model.addAttribute("educationList", educationList);
    model.addAttribute("projectList", projectList);
    model.addAttribute("skillList", skillList);

    model.addAttribute("editMode", Boolean.FALSE);   // 🔥 VERY IMPORTANT

    return "resume";
}



    // ================= UPDATE FULL RESUME =================

    @PostMapping("/update-full-resume")
    public String updateFullResume(@RequestParam String name,
                                   @RequestParam String email,
                                   @RequestParam String phone,
                                   @RequestParam String address,
                                   @RequestParam String summary,
                                   HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        user.setName(name);
        user.setEmail(email);
        userService.saveUser(user);

        Profile profile = profileService.getLatestProfile();
        if (profile == null)
            profile = new Profile();

        profile.setPhone(phone);
        profile.setAddress(address);
        profile.setSummary(summary);
        profileService.saveProfile(profile);

        session.setAttribute("loggedUser", user);

        return "redirect:/resume";
    }

    // ================= DOWNLOAD PDF =================

    @GetMapping("/download-pdf")
    public ResponseEntity<byte[]> downloadResumePDF(HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");
        if (user == null)
            return ResponseEntity.badRequest().build();

        Profile profile = profileService.getLatestProfile();
        List<Education> edu = educationService.getAllEducation();
        List<Project> proj = projectService.getAllProjects();
        List<Skill> skills = skillService.getAllSkills();

        int atsScore = atsService.calculateScore(profile, edu, proj, skills);

        byte[] pdf = pdfService.generateResumePDF(user, edu, proj, skills, atsScore);

        ResumeHistory history = new ResumeHistory();
        history.setUser(user);
        history.setFileName("resume_" + System.currentTimeMillis() + ".pdf");
        history.setCreatedAt(LocalDateTime.now());
        historyService.save(history);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=resume.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    // ================= HISTORY =================

    @GetMapping("/history")
    public String resumeHistory(Model model, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");
        if (user == null)
            return "redirect:/login";

        List<ResumeHistory> list = historyService.getByUser(user);
        model.addAttribute("history", list);

        return "history";
    }

    // ================= LOGOUT =================

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/edit-resume")
public String editResume(Model model, HttpSession session) {

    User user = (User) session.getAttribute("loggedUser");

    if (user == null) {
        return "redirect:/login";
    }

    Profile profile = profileService.getLatestProfile();
    if (profile == null) {
        profile = new Profile();
    }

    List<Education> educationList = educationService.getAllEducation();
    List<Project> projectList = projectService.getAllProjects();
    List<Skill> skillList = skillService.getAllSkills();

    model.addAttribute("user", user);
    model.addAttribute("profile", profile);
    model.addAttribute("educationList", educationList);
    model.addAttribute("projectList", projectList);
    model.addAttribute("skillList", skillList);

    model.addAttribute("editMode", true);

    return "resume";
}

@GetMapping("/jd")
public String jdPage() {
    return "jd";   // means jd.html
}
// ================= EDUCATION LIST =================
@GetMapping("/education-list")
public String educationList(Model model, HttpSession session) {

    User user = (User) session.getAttribute("loggedUser");

    if (user == null) {
        return "redirect:/login";
    }

    List<Education> educationList = educationService.getAllEducation();

    model.addAttribute("educationList", educationList);
    model.addAttribute("user", user);

    return "education-list";
}

}
