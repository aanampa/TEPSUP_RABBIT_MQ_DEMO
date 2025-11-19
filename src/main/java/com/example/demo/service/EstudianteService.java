package com.example.demo.service;

import com.example.demo.model.Estudiante;
import com.example.demo.repository.EstudianteRepository;
import com.example.demo.dto.EstudianteRequest;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;
    private final RabbitTemplate rabbitTemplate;

    @Value("${app.rabbitmq.exchange}")
    private String exchange;

    @Value("${app.rabbitmq.routing-key}")
    private String routingKey;

    public Estudiante registrarEstudiante(EstudianteRequest request) {
        // 1. Mapear DTO a Entidad
        Estudiante estudiante = new Estudiante();
        estudiante.setNombre(request.getNombre());
        estudiante.setApellido(request.getApellido());
        estudiante.setDni(request.getDni());
        estudiante.setEmail(request.getEmail());
        estudiante.setTelefono(request.getTelefono());
        estudiante.setFechaNacimiento(request.getFechaNacimiento());
        estudiante.setDireccion(request.getDireccion());

        // 2. Guardar en PostgreSQL
        Estudiante nuevoEstudiante = estudianteRepository.save(estudiante);

        // 3. Enviar mensaje a RabbitMQ para el email de bienvenida
        rabbitTemplate.convertAndSend(exchange, routingKey, nuevoEstudiante.getEmail());

        return nuevoEstudiante;
    }
}