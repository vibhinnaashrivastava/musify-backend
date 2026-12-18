package com.musify.services.implementation;

import com.musify.dto.AdminRegisterRequest;
import com.musify.dto.RegisterRequest;
import com.musify.dto.UserResponse;
import com.musify.model.User;
import com.musify.repository.UserRepository;
import com.musify.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImplementation implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${admin.signup.key}")
    private String adminSignupKey;

    @Override
    public UserResponse addUser(RegisterRequest registerRequest) {
        // Check email existence.
        if(userRepository.existsByUserEmail(registerRequest.getUserEmail())){
            throw new RuntimeException("User from this email is already exist !!");
        }
        User newUser = new User();
        newUser.setUserId(UUID.randomUUID().toString());
        newUser.setUserName(registerRequest.getUserName());
        newUser.setUserEmail(registerRequest.getUserEmail());
        newUser.setUserPassword(passwordEncoder.encode(registerRequest.getUserPassword()));
        newUser.setRole(User.Role.USER);

        userRepository.save(newUser);

        UserResponse savedUser = UserResponse.builder()
                .userId(newUser.getUserId())
                .userName(newUser.getUserName())
                .userEmail(newUser.getUserEmail())
                .role(UserResponse.Role.USER)
                .build();

        return savedUser;
    }

    @Override
    public UserResponse addAdminUser(AdminRegisterRequest request) {
        if (request.getAdminKey() == null || !request.getAdminKey().equals(adminSignupKey)) {
            throw new RuntimeException("Invalid admin invitation key !!");
        }
        if (userRepository.existsByUserEmail(request.getUserEmail())) {
            throw new RuntimeException("User from this email is already exist !!");
        }

        User adminUser = new User();
        adminUser.setUserId(UUID.randomUUID().toString());
        adminUser.setUserName(request.getUserName());
        adminUser.setUserEmail(request.getUserEmail());
        adminUser.setUserPassword(passwordEncoder.encode(request.getUserPassword()));
        adminUser.setRole(User.Role.ADMIN);
        userRepository.save(adminUser);

        return UserResponse.builder()
                .userId(adminUser.getUserId())
                .userName(adminUser.getUserName())
                .userEmail(adminUser.getUserEmail())
                .role(UserResponse.Role.ADMIN)
                .build();
    }

    @Override
    public User findByEmail(String userEmail) {
        User existingUser = userRepository.findByUserEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User from this email id not exist !!"));
        return existingUser;
    }
}
