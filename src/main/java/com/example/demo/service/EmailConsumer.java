package com.example.demo.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailConsumer {

    private final JavaMailSender mailSender;

    @RabbitListener(queues = "${app.rabbitmq.queue}")
    public void handleWelcomeEmail(String email) {
        log.info("Recibido el email {} para enviar bienvenida.", email);
        
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("no-reply@miuniversidad.com");
            message.setTo(email);
            message.setSubject("¡Bienvenido a la Universidad!");
            message.setText("Hola,\n\nTe damos la más cordial bienvenida. Tu registro ha sido exitoso.\n\nAtentamente,\nEl Equipo de la Universidad.");
            
            mailSender.send(message);
            log.info("Correo de bienvenida enviado exitosamente a {}", email);
            
        } catch (Exception e) {
            log.error("Error al enviar el correo a {}: {}", email, e.getMessage());
            // En un caso real, podrías re-encolar o enviar a una Dead Letter Queue (DLQ)
        }
    }
}