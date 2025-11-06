package upeu.edu.pe.app_post.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import upeu.edu.pe.app_post.entity.Tarea;
import upeu.edu.pe.app_post.exception.ResourceNotFoundException;
import upeu.edu.pe.app_post.repository.TareaRepository;
import upeu.edu.pe.app_post.service.TareaService;

import java.util.List;
import java.util.Optional;

@Service
public class TareaServiceImpl implements TareaService {
    
    @Autowired
    private TareaRepository tareaRepository;
    
    @Override
    public List<Tarea> listarTodas() {
        return tareaRepository.findAll();
    }
    
    @Override
    public Optional<Tarea> obtenerPorId(Long id) {
        return tareaRepository.findById(id);
    }
    
    @Override
    public Tarea crear(Tarea tarea) {
        return tareaRepository.save(tarea);
    }
    
    @Override
    public Tarea actualizar(Long id, Tarea tareaDetalles) {
        Tarea tarea = tareaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id: " + id));
        
        tarea.setTitulo(tareaDetalles.getTitulo());
        tarea.setDescripcion(tareaDetalles.getDescripcion());
        tarea.setFechaEntrega(tareaDetalles.getFechaEntrega());
        tarea.setEstado(tareaDetalles.getEstado());
        
        return tareaRepository.save(tarea);
    }
    
    @Override
    public void eliminar(Long id) {
        Tarea tarea = tareaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id: " + id));
        
        tareaRepository.delete(tarea);
    }
}
