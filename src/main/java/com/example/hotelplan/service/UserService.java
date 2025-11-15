package com.example.hotelplan.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.hotelplan.entity.User;
import com.example.hotelplan.exception.ExistsEmailException;
import com.example.hotelplan.form.UserForm;
import com.example.hotelplan.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void createUser(UserForm userForm) {
        User macherEmail = userRepository.selectUserByEmail(userForm.getEmail());
        if (macherEmail == null) {
            User user = new User();
            user.setEmail(userForm.getEmail());

            String hashedPassword = passwordEncoder.encode(userForm.getPassword());
            user.setPassword(hashedPassword);

            userRepository.insertUser(user);
        } else {
            throw new ExistsEmailException("すでにそのメールアドレスは存在しています。");
        }

    }

}
