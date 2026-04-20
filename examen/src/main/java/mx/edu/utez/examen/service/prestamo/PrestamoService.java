package mx.edu.utez.examen.service.prestamo;

import mx.edu.utez.examen.controller.dto.PrestamoDTO;
import mx.edu.utez.examen.model.equipo.BeanEquipo;
import mx.edu.utez.examen.model.equipo.EquipoRepository;
import mx.edu.utez.examen.model.prestamo.BeanPrestamo;
import mx.edu.utez.examen.model.prestamo.EstadoPrestamo;
import mx.edu.utez.examen.model.prestamo.PrestamoRepository;
import mx.edu.utez.examen.model.usuario.BeanUsuario;
import mx.edu.utez.examen.model.usuario.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final EquipoRepository equipoRepository;
    private final UsuarioRepository usuarioRepository;

    public PrestamoService(PrestamoRepository prestamoRepository, EquipoRepository equipoRepository, UsuarioRepository usuarioRepository) {
        this.prestamoRepository = prestamoRepository;
        this.equipoRepository = equipoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public BeanPrestamo solicitarPrestamo(PrestamoDTO dto) {
        BeanPrestamo prestamo = new BeanPrestamo();

        BeanUsuario usuario = usuarioRepository.findById(dto.getUsuario().getId()).orElse(null);
        BeanEquipo equipo = equipoRepository.findById(dto.getEquipo().getId()).orElse(null);

        prestamo.setUsuario(usuario);
        prestamo.setEquipo(equipo);
        prestamo.setFechaSolicitud(LocalDate.now());

        boolean rechazado = false;

        if (usuario == null || !usuario.getActivo()) {
            rechazado = true;
        } else {
            long activos = prestamoRepository.countByUsuarioIdAndEstadoIn(
                    usuario.getId(),
                    List.of(EstadoPrestamo.SOLICITADO, EstadoPrestamo.APROBADO)
            );
            if (activos >= 2) rechazado = true;
        }

        if (equipo == null || !equipo.getDisponible()) {
            rechazado = true;
        }

        if (rechazado) {
            prestamo.setEstado(EstadoPrestamo.RECHAZADO);
        } else {
            prestamo.setEstado(EstadoPrestamo.SOLICITADO);
        }

        return prestamoRepository.save(prestamo);
    }

    @Transactional
    public BeanPrestamo aprobarPrestamo(Long idPrestamo) {
        BeanPrestamo prestamo = prestamoRepository.findById(idPrestamo)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado :("));

        if (prestamo.getEstado() == EstadoPrestamo.SOLICITADO) {
            prestamo.setEstado(EstadoPrestamo.APROBADO);
            prestamo.getEquipo().setDisponible(false);
            return prestamoRepository.save(prestamo);
        }
        throw new RuntimeException("Solo se pueden aprobar préstamos que tengan estado SOLICITADO");
    }

    @Transactional
    public BeanPrestamo registrarDevolucion(Long idPrestamo) {
        BeanPrestamo prestamo = prestamoRepository.findById(idPrestamo)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado :("));

        prestamo.setEstado(EstadoPrestamo.DEVUELTO);
        prestamo.getEquipo().setDisponible(true);
        prestamo.setFechaDevolucion(java.time.LocalDate.now());
        return prestamoRepository.save(prestamo);
    }

    @Transactional
    public BeanPrestamo rechazarPrestamo(Long idPrestamo) {
        BeanPrestamo prestamo = prestamoRepository.findById(idPrestamo)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        if (prestamo.getEstado() == EstadoPrestamo.SOLICITADO) {
            prestamo.setEstado(EstadoPrestamo.RECHAZADO);
            return prestamoRepository.save(prestamo);
        }
        throw new RuntimeException("Solo se puede rechazar si el prestamo se encuentra en estado SOLICITADO");
    }
}