/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.macrom.verbon2.repository;

/**
 *
 * @author macrom
 */
import java.time.LocalDateTime;
import ru.macrom.verbon2.model.VerificationCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface VerificationCodeRepository extends JpaRepository<VerificationCode, Long> {
    
    Optional<VerificationCode> findByPhoneNumberAndCodeAndUsedFalse(String phoneNumber, String code);
    
    Optional<VerificationCode> findTopByPhoneNumberOrderByCreatedAtDesc(String phoneNumber);
    
    int countByPhoneNumberAndCreatedAtAfter(String phoneNumber, LocalDateTime since);
}