package com.resume.resumeapp.service;

import com.resume.resumeapp.entity.User;

public interface UserService {

    User saveUser(User user);

    User login(String email, String password);
}
