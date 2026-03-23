package com.tareas.gestor.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.tareas.gestor.model.Tarea;



public interface TareaRepository extends JpaRepository<Tarea, Long> {

    
}
