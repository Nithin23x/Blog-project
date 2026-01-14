package com.blog.service;

import java.util.List;
import com.blog.entity.User;

public interface UserInterface {
    public User registerUser(User user);

    public User loginUser(String email, String pwd);

    public boolean isEmailAlreadyRegistered(String email);
}