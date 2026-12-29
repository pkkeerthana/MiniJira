package com.example.miniTracker.config;

import com.example.miniTracker.entity.User;
import com.example.miniTracker.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository users;

    public DataSeeder(UserRepository users) { this.users = users; }

    @Override
    public void run(String... args) {
        if (users.count() > 0) return;
        for (String[] u : new String[][] {
                {"Asha", "asha@example.com"}, {"Ravi", "ravi@example.com"}, {"Meena", "meena@example.com"}}) {
            User user = new User();
            user.setName(u[0]);
            user.setEmail(u[1]);
            user.setPassword("secret123");   // plain for now, BCrypt comes with security
            user.setCreatedAt(LocalDateTime.now());
            users.save(user);
        }
    }
}