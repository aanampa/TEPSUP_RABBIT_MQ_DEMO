package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "estudiante")
@Data // Genera getters, setters, toString, etc. (Lombok)
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long estudianteId;

    private String nombre;
    private String apellido;

    @Column(unique = true)
    private String dni;

    @Column(unique = true)
    private String email;

    private String telefono;
    private LocalDate fechaNacimiento;
    private String direccion;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "fecha_registro", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime fechaRegistro = LocalDateTime.now();

    private Boolean activo = true;
}