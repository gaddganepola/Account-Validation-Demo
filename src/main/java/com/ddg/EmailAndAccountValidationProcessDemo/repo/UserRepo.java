package com.ddg.EmailAndAccountValidationProcessDemo.repo;

import com.ddg.EmailAndAccountValidationProcessDemo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer> {
    User findByActivationToken(String token);
}
