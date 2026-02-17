package com.resume.resumeapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resume.resumeapp.entity.ResumeHistory;
import com.resume.resumeapp.entity.User;
import com.resume.resumeapp.repository.ResumeHistoryRepository;

@Service
public class ResumeHistoryService {

    @Autowired
    private ResumeHistoryRepository repo;

    public void save(ResumeHistory history) {
        repo.save(history);
    }

    public List<ResumeHistory> getByUser(User user) {
        return repo.findByUser(user);
    }
}
