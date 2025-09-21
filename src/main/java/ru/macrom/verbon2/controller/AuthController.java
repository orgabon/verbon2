/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.macrom.verbon2.controller;

/**
 *
 * @author macrom
 */
import ru.macrom.verbon2.service.VerificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import ru.macrom.verbon2.model.User;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    private VerificationService verificationService;
    
    @PostMapping("/request-code")
    public ResponseEntity<?> requestVerificationCode(@RequestBody Map<String, String> request) {
        try {
            String phoneNumber = request.get("phoneNumber");
            verificationService.sendVerificationCode(phoneNumber);
            
            Map<String, String> response = new HashMap<>();
            response.put("message", "Verification code sent");
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @PostMapping("/verify-code")
    public ResponseEntity<?> verifyCode(@RequestBody Map<String, String> request) {
        try {
            String phoneNumber = request.get("phoneNumber");
            String code = request.get("code");
            
            //boolean isValid = verificationService.verifyCode(phoneNumber, code);
            
            User user = verificationService.verifyCodeAndCreateUser(phoneNumber, code);
            
            Map<String, Object> response = new HashMap<>();
            
                response.put("success", true);
                response.put("message", "Code verified successfully");
                response.put("user", createUserResponse(user));
                // Здесь можно создать JWT токен или сессию
                return ResponseEntity.ok(response);
            
            
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    private Map<String, Object> createUserResponse(User user) {
        Map<String, Object> userResponse = new HashMap<>();
        userResponse.put("id", user.getId());
        userResponse.put("phoneNumber", user.getPhoneNumber());
        userResponse.put("username", user.getUsername());
        userResponse.put("email", user.getEmail());
        userResponse.put("createdAt", user.getCreatedAt());
        return userResponse;
    }
}
