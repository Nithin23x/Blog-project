package com.blog.service;

import java.util.List;

import com.blog.entity.User;
import com.blog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserInterface{


    @Autowired
    private UserRepository userRepository;

    @Override
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User loginUser(String email, String pwd) {
        List<User> users = userRepository.findByEmailAndPwd(email, pwd);
        return users.isEmpty() ? null : users.get(0);  // Avoid exception
    }

    @Override
    public boolean isEmailAlreadyRegistered(String email) {
        return !userRepository.findByEmail(email).isEmpty();
    }

}