package com.esprit.microservice.produit.Produit.Service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendProductCreatedEmail(String toEmail, String productName) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Produit ajouté avec succès");
        message.setText("Le produit '" + productName + "' a été ajouté avec succès.");

        mailSender.send(message);
    }
}