package com.tareas.gestor.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tareas.gestor.model.Tarea;
import com.tareas.gestor.service.TareaService;




@RestController
@RequestMapping("/api/tareas")
@CrossOrigin("*")


public class TareaController {
    @Autowired
    private TareaService service;

    @GetMapping
    public List<Tarea> listar() {
        return service.listar();
    }

    @PostMapping
    public Tarea guardar(@RequestBody Tarea t) {
        return service.guardar(t);
    }


    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
    
    
}
