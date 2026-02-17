package com.resume.resumeapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resume.resumeapp.entity.Profile;

public interface ProfileRepository extends JpaRepository<Profile, Long> {

}
