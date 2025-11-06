package upeu.edu.pe.app_post.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import upeu.edu.pe.app_post.entity.Tarea;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {
}
