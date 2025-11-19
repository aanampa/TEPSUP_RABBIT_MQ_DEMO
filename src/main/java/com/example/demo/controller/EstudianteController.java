package com.example.demo.controller;

import com.example.demo.model.Estudiante;
import com.example.demo.dto.EstudianteRequest;
import com.example.demo.service.EstudianteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/estudiantes")
@RequiredArgsConstructor
public class EstudianteController {

    private final EstudianteService estudianteService;

    @PostMapping
    public ResponseEntity<Estudiante> registrarEstudiante(@RequestBody EstudianteRequest request) {
        Estudiante nuevoEstudiante = estudianteService.registrarEstudiante(request);
        return new ResponseEntity<>(nuevoEstudiante, HttpStatus.CREATED);
    }
}