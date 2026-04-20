package mx.edu.utez.examen.model.prestamo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrestamoRepository extends JpaRepository<BeanPrestamo, Long> {
    long countByUsuarioIdAndEstadoIn(Long usuarioId, List<EstadoPrestamo> estados);
}
