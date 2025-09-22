/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.macrom.verbon2.config;

/**
 *
 * @author macrom
 */
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SmsConfig {
    
    @Value("${smsc.login}")
    private String login;
    
    @Value("${smsc.password}")
    private String password;
    
    @Value("${smsc.url:https://smsc.ru/sys/send.php}")
    private String url;
    
    public String getLogin() { return login; }
    public String getPassword() { return password; }
    public String getUrl() { return url; }
}
