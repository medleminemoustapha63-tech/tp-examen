package com.fst.marketPlace.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    public void sendContactEmail(String name, String email, String message) {
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo("contact@marketplace.com");
        mail.setSubject("Nouveau message de " + name);
        mail.setText("Email: " + email + "\n\nMessage:\n" + message);
        mailSender.send(mail);
    }
    
    public void sendWelcomeEmail(String to, String username) {
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(to);
        mail.setSubject("Bienvenue sur MarketPlace !");
        mail.setText("Bonjour " + username + ",\n\nBienvenue sur MarketPlace ! " +
                    "Vous pouvez maintenant acheter et vendre des véhicules.\n\n" +
                    "Cordialement,\nL'équipe MarketPlace");
        mailSender.send(mail);
    }
}