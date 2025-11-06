package upeu.edu.pe.app_post.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TareaDTO {
    
    @NotBlank(message = "El título no puede estar vacío")
    @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
    private String titulo;
    
    @NotBlank(message = "La descripción no puede estar vacía")
    @Size(min = 10, max = 500, message = "La descripción debe tener entre 10 y 500 caracteres")
    private String descripcion;
    
    @NotNull(message = "La fecha de entrega no puede ser nula")
    @FutureOrPresent(message = "La fecha de entrega debe ser hoy o en el futuro")
    private LocalDate fechaEntrega;
    
    @NotBlank(message = "El estado no puede estar vacío")
    @Pattern(regexp = "PENDIENTE|EN_PROGRESO|COMPLETADO|CANCELADO", 
             message = "El estado debe ser: PENDIENTE, EN_PROGRESO, COMPLETADO o CANCELADO")
    private String estado;
}
