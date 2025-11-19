package com.example.demo.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class EstudianteRequest {
    private String nombre;
    private String apellido;
    private String dni;
    private String email;
    private String telefono;
    private LocalDate fechaNacimiento;
    private String direccion;
}