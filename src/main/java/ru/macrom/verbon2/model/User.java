/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.macrom.verbon2.model;

/**
 *
 * @author macrom
 */
import jakarta.persistence.*; // Обратите внимание на jakarta.persistence (это и есть Jakarta EE)!
import java.time.LocalDateTime;
import lombok.Data; // Импорт Lombok

@Entity
@Table(name = "users") // Явно указываем имя таблицы в БД
@Data // Lombok аннотация: автоматически создает геттеры, сеттеры, toString и т.д.
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true) // Ограничения на уровне БД
    private String phoneNumber;
    
    @Column(name = "username") 
    private String username;

    @Column(name = "email")
    private String email;
    
    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    @Column(nullable = false)
    private boolean active = true;

    // Конструкторы (Lombok тоже может их создать, но иногда нужны свои)
    public User() {
        this.createdAt = LocalDateTime.now();
    }

    
}