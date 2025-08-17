package com.ddg.EmailAndAccountValidationProcessDemo.service;

import com.ddg.EmailAndAccountValidationProcessDemo.model.User;
import com.ddg.EmailAndAccountValidationProcessDemo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public User addUser(User user) {
        user.setActive(false);
        user.setActivationToken(generateActivationToken());
        return userRepo.save(user);
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public User getUserById(int id) {
        return userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    private String generateActivationToken() {
        return UUID.randomUUID().toString();
    }
}
