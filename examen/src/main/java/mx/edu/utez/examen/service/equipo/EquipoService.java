package mx.edu.utez.examen.service.equipo;

import mx.edu.utez.examen.model.equipo.BeanEquipo;
import mx.edu.utez.examen.model.equipo.EquipoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipoService {

    EquipoRepository equipoRepository;

    public EquipoService(EquipoRepository equipoRepository) {
        this.equipoRepository = equipoRepository;
    }

    public List<BeanEquipo> buscarEquipoDisponiblePorNombre(String nombre){
        return equipoRepository.findByNombreContainingIgnoreCaseAndDisponibleTrue(nombre);
    }
}
