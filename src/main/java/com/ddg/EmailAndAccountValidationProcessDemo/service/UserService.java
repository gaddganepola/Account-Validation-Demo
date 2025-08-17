package com.ddg.EmailAndAccountValidationProcessDemo.service;

import com.ddg.EmailAndAccountValidationProcessDemo.model.User;
import com.ddg.EmailAndAccountValidationProcessDemo.repo.UserRepo;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private MailService mailService;

    public User addUser(User user) throws IOException, MessagingException {
        user.setActive(false);
        user.setActivationToken(generateActivationToken());
        User registeredUser = userRepo.save(user);
        mailService.sendAccountActivationEmail(user);
        return registeredUser;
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

    public String activateUser(String token) {

        User user = userRepo.findByActivationToken(token);
        if (user != null) {
            user.setActive(true);
            user.setActivationToken(null);
            userRepo.save(user);
            return "User activated successfully";
        }

        return "No user found";
    }
}
