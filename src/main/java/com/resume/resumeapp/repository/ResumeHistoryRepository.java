package com.resume.resumeapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resume.resumeapp.entity.ResumeHistory;
import com.resume.resumeapp.entity.User;

public interface ResumeHistoryRepository
        extends JpaRepository<ResumeHistory, Long> {

    List<ResumeHistory> findByUser(User user);
}
