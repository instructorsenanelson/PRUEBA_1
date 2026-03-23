package com.tareas.gestor.service;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tareas.gestor.model.Tarea;
import com.tareas.gestor.repository.TareaRepository;



@Service
public class TareaService {

    @Autowired
    private TareaRepository repo;
    
    
    public List<Tarea> listar(){
        return repo.findAll();
    }

    public Tarea guardar (Tarea t) {
        return repo.save(t);
    }
    public void eliminar(Long id) {
        repo.deleteById(id);
    }

}
