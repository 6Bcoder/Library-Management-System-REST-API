package com.example.Library.util;

import com.example.Library.model.User;
import com.example.Library.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        Optional<User> admin = userRepository.findByUsername("admin");
        if (admin.isEmpty()) {
            User adminUser = new User();
            adminUser.setUsername("admin");
            adminUser.setName("Admin User");
            adminUser.setPassword(passwordEncoder.encode("adLib@789"));
            adminUser.setRole("ROLE_ADMIN");
            userRepository.save(adminUser);
            System.out.println("Admin user created with username: admin");
        }
    }
}
