/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.macrom.verbon2.service;

/**
 *
 * @author macrom
 */
import ru.macrom.verbon2.model.VerificationCode;
import ru.macrom.verbon2.repository.VerificationCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Optional;
import ru.macrom.verbon2.model.User;
import ru.macrom.verbon2.repository.UserRepository;

@Service
public class VerificationService {
    
    @Autowired
    private VerificationCodeRepository verificationCodeRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private SmsService smsService;
    
    private static final int CODE_EXPIRATION_MINUTES = 5;
    private static final int MAX_ATTEMPTS_PER_HOUR = 5;
    
    @Transactional
    public String sendVerificationCode(String phoneNumber) {
        try {
        // Проверяем лимит запросов
            LocalDateTime oneHourAgo = LocalDateTime.now().minusHours(1);
            int recentAttempts = verificationCodeRepository.countByPhoneNumberAndCreatedAtAfter(
                phoneNumber, oneHourAgo);
            
            if (recentAttempts >= MAX_ATTEMPTS_PER_HOUR) {
                throw new RuntimeException("Слишком много запросов. Попробуйте позже.");
            }
            
            // Генерируем код
            String code = smsService.generateVerificationCode();
            
            // Отправляем SMS через SMSC
            smsService.sendVerificationCode(phoneNumber, code);
            
            // Сохраняем код в базу
            VerificationCode verificationCode = new VerificationCode(
                phoneNumber, code, CODE_EXPIRATION_MINUTES);
            verificationCodeRepository.save(verificationCode);
            
            return "Код отправлен на номер " + phoneNumber;
            
        } catch (Exception e) {
            throw new RuntimeException("Ошибка отправки SMS: " + e.getMessage());
        }
    }
    
    @Transactional
    public User verifyCodeAndCreateUser(String phoneNumber, String code) {
        Optional<VerificationCode> verificationCodeOpt = verificationCodeRepository
            .findByPhoneNumberAndCodeAndUsedFalse(phoneNumber, code);
        
        if (verificationCodeOpt.isEmpty()) {
            throw new RuntimeException("Invalid code");
        }
        
        VerificationCode verificationCode = verificationCodeOpt.get();
        
        if (verificationCode.isExpired()) {
            throw new RuntimeException("Code expired");
        }
        
        // Помечаем код как использованный
        verificationCode.setUsed(true);
        verificationCodeRepository.save(verificationCode);
        
        // Проверяем, существует ли пользователь с таким номером
        Optional<User> existingUser = userRepository.findByPhoneNumber(phoneNumber);
        
        if (existingUser.isPresent()) {
            return existingUser.get(); // Возвращаем существующего пользователя
        }
        
        // Создаем нового пользователя
        User newUser = new User();
        newUser.setPhoneNumber(phoneNumber);
        newUser.setCreatedAt(LocalDateTime.now());
        newUser.setActive(true);
        
        return userRepository.save(newUser);
    }
}
