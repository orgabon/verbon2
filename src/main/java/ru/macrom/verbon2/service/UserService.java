/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.macrom.verbon2.service;

/**
 *
 * @author macrom
 */
import ru.macrom.verbon2.model.User;
import ru.macrom.verbon2.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> getUserByEmail(String email) {
        // Просто делегируем вызов репозиторию
        return userRepository.findByEmail(email);
    }
    
    public Optional<User> getUserByPhone(String phone) {
        // Просто делегируем вызов репозиторию
        return userRepository.findByPhoneNumber(phone);
    }
    
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}