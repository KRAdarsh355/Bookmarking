package com.mashup.exam.Service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.mashup.exam.Model.User;
import com.mashup.exam.Repository.UserRepo;

@Service
public class UserService {

    private final UserRepo userRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepo userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		}

    public boolean registerUser(User user) {

        if (userRepository.existsByUsername(user.getUsername())) {
            return false;
        }
   
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);

        return true;
    }
}