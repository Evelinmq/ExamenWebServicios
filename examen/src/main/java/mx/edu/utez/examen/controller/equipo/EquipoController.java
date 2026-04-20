package mx.edu.utez.examen.controller.equipo;

import mx.edu.utez.examen.model.equipo.BeanEquipo;
import mx.edu.utez.examen.service.equipo.EquipoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipo")
@CrossOrigin({"*"})
public class EquipoController {
    private final EquipoService equipoService;

    public EquipoController(EquipoService equipoService) {
        this.equipoService = equipoService;
    }

    @GetMapping("/disponibles")
    public List<BeanEquipo> buscarDisponibles(@RequestParam String nombre) {
        return equipoService.buscarEquipoDisponiblePorNombre(nombre);
    }
}
