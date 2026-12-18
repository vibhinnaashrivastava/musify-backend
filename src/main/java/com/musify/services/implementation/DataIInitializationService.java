package com.musify.services.implementation;

import com.musify.model.User;
import com.musify.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class DataIInitializationService implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        createDefaultAdminUser();
    }

    private void createDefaultAdminUser(){
        // Check whether the admin already exists.
        if(!userRepository.existsByUserEmail("adminmusify@gmail.com")){
            User adminUser = User.builder()
                    .userId(UUID.randomUUID().toString())
                    .userName("Admin Musify")
                    .userEmail("adminmusify@gmail.com")
                    .userPassword(passwordEncoder.encode("Admin@123"))
                    .role(User.Role.ADMIN)
                    .build();
            userRepository.save(adminUser);
            log.info("Default admin user created with email : adminmusify@gmail.com");
        }
        else{
            log.info("User already exists");
        }
    }
}
