/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.macrom.verbon2.service;

/**
 *
 * @author macrom
 */
import ru.macrom.verbon2.config.SmsConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class SmscService {
    
    @Autowired
    private SmsConfig smsConfig;
    
    private final WebClient webClient;
    
    public SmscService() {
        this.webClient = WebClient.builder()
            .baseUrl("https://smsc.ru")
            .build();
    }
    
    public void sendSms(String phoneNumber, String message) {
        try {
            // Кодируем параметры для URL
            String encodedMessage = URLEncoder.encode(message, StandardCharsets.UTF_8);
            String encodedPhone = URLEncoder.encode(phoneNumber, StandardCharsets.UTF_8);
            
            // Формируем URL запрос
            String url = String.format("/sys/send.php?login=%s&psw=%s&phones=%s&mes=%s&fmt=3",
                smsConfig.getLogin(),
                smsConfig.getPassword(),
                encodedPhone,
                encodedMessage);
            
            // Отправляем запрос к SMSC API
            SmscResponse response = webClient.get()
                .uri(url)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(SmscResponse.class)
                .block(); // Блокируем для синхронного вызова
            
            if (response != null && response.getErrorCode() != null) {
                throw new RuntimeException("SMS sending failed: " + response.getError());
            }
            
            System.out.println("SMS sent successfully to " + phoneNumber);
            
        } catch (Exception e) {
            System.err.println("Failed to send SMS: " + e.getMessage());
            throw new RuntimeException("SMS sending failed: " + e.getMessage());
        }
    }
    
    // Вспомогательный метод для отправки кода верификации
    public void sendVerificationCode(String phoneNumber, String code) {
        String message = "" + code + "";
        sendSms(phoneNumber, message);
    }
    
    // Класс для парсинга ответа от SMSC
    public static class SmscResponse {
        private Integer id;
        private Integer cnt;
        private Integer errorCode;
        private String error;
        
        // Геттеры и сеттеры
        public Integer getId() { return id; }
        public void setId(Integer id) { this.id = id; }
        
        public Integer getCnt() { return cnt; }
        public void setCnt(Integer cnt) { this.cnt = cnt; }
        
        public Integer getErrorCode() { return errorCode; }
        public void setErrorCode(Integer errorCode) { this.errorCode = errorCode; }
        
        public String getError() { return error; }
        public void setError(String error) { this.error = error; }
    }
}
