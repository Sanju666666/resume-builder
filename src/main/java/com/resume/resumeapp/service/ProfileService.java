package com.resume.resumeapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resume.resumeapp.entity.Profile;
import com.resume.resumeapp.repository.ProfileRepository;

@Service
public class ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    // Save Profile
    public void saveProfile(Profile profile) {
        profileRepository.save(profile);
    }

    // Get All Profiles
    public List<Profile> getAllProfiles() {
        return profileRepository.findAll();
    }

    // Get Latest Profile (For ATS)
    public Profile getLatestProfile() {

        List<Profile> list = profileRepository.findAll();

        if (list.isEmpty()) {
            return null;
        }

        return list.get(list.size() - 1);
    }
}
