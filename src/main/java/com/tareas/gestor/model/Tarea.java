package com.tareas.gestor.model;


import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data

public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long ind;

    private String titulo;
    private String descripcion;
    private boolean completada;
    
}
