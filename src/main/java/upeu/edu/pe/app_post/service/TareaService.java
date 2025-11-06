package upeu.edu.pe.app_post.service;

import java.util.List;
import java.util.Optional;

import upeu.edu.pe.app_post.entity.Tarea;

public interface TareaService {
    
    List<Tarea> listarTodas();
    
    Optional<Tarea> obtenerPorId(Long id);
    
    Tarea crear(Tarea tarea);
    
    Tarea actualizar(Long id, Tarea tarea);
    
    void eliminar(Long id);
}
