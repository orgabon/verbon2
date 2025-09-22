/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.macrom.verbon2.service;

/**
 *
 * @author macrom
 */
import org.springframework.stereotype.Service;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class SmsService {
    
    @Autowired
    private SmscService smscService;
    
    // Заглушка для отправки SMS - в реальности интегрируйте с SMS-провайдером
    public void sendVerificationCode(String phoneNumber, String code) {
        // TODO: Интеграция с реальным SMS-сервисом (Twilio, SMS.ru, etc.)
        System.out.println("SMS to " + phoneNumber + ": Your verification code is: " + code);
        
        smscService.sendVerificationCode(phoneNumber, code);
        
        
        // Пример интеграции с SMS.ru:
        // smsClient.send(phoneNumber, "Your verification code: " + code);
    }
    
    public String generateVerificationCode() {
        // Генерируем 6-значный цифровой код
        return RandomStringUtils.randomNumeric(4);
    }
}
