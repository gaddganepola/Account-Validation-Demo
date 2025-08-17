package com.ddg.EmailAndAccountValidationProcessDemo.service;

import com.ddg.EmailAndAccountValidationProcessDemo.model.User;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendAccountActivationEmail(User user) throws IOException, MessagingException {
        ClassPathResource resource = new ClassPathResource("templates/activation_email.html");
        String htmlContent = Files.readString(resource.getFile().toPath());

        String activationLink = "http://localhost:8080/user/activate?token=" + user.getActivationToken();

        htmlContent = htmlContent.replace("{{username}}", user.getFirstName() + " " + user.getLastName());
        htmlContent = htmlContent.replace("{{activationLink}}", activationLink);

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message);
        helper.setFrom("ddg@ddg.com");
        helper.setTo(user.getEmail());
        helper.setSubject("Account Activation");
        helper.setText(htmlContent, true);
        mailSender.send(message);



    }

}
