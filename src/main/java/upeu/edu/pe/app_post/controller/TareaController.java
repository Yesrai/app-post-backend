package upeu.edu.pe.app_post.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import upeu.edu.pe.app_post.entity.Tarea;
import upeu.edu.pe.app_post.exception.ResourceNotFoundException;
import upeu.edu.pe.app_post.service.TareaService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tareas")
@CrossOrigin(origins = "*", maxAge = 3600)
public class TareaController {
    
    @Autowired
    private TareaService tareaService;
 
    @GetMapping
    public ResponseEntity<List<Tarea>> listarTodas() {
        List<Tarea> tareas = tareaService.listarTodas();
        return ResponseEntity.ok(tareas);
    }
    
  
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        try {
            Optional<Tarea> tarea = tareaService.obtenerPorId(id);
            if (tarea.isPresent()) {
                return ResponseEntity.ok(tarea.get());
            } else {
                return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Tarea no encontrada con id: " + id);
            }
        } catch (Exception e) {
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al obtener la tarea: " + e.getMessage());
        }
    }
    
    /**
     * Crear una nueva tarea
     * POST /api/tareas
     */
    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Tarea tarea) {
        try {
            Tarea nuevaTarea = tareaService.crear(tarea);
            return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nuevaTarea);
        } catch (Exception e) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Error al crear la tarea: " + e.getMessage());
        }
    }
    
    /**
     * Actualizar una tarea existente
     * PUT /api/tareas/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Tarea tareaDetalles) {
        try {
            Tarea tareaActualizada = tareaService.actualizar(id, tareaDetalles);
            return ResponseEntity.ok(tareaActualizada);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Error al actualizar la tarea: " + e.getMessage());
        }
    }
    
    /**
     * Eliminar una tarea
     * DELETE /api/tareas/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            tareaService.eliminar(id);
            return ResponseEntity
                .ok("Tarea eliminada correctamente");
        } catch (ResourceNotFoundException e) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al eliminar la tarea: " + e.getMessage());
        }
    }
}
