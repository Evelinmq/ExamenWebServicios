package mx.edu.utez.examen.controller.prestamo;

import mx.edu.utez.examen.controller.dto.PrestamoDTO;
import mx.edu.utez.examen.model.prestamo.BeanPrestamo;
import mx.edu.utez.examen.service.prestamo.PrestamoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prestamo")
@CrossOrigin({"*"})
public class PrestamoController {
    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping("/solicitar")
    public BeanPrestamo solicitar(@RequestBody PrestamoDTO dto) {
        return prestamoService.solicitarPrestamo(dto);
    }

    @PatchMapping("/aprobar/{id}")
    public BeanPrestamo aprobar(@PathVariable Long id) {
        return prestamoService.aprobarPrestamo(id);
    }

    @PatchMapping("/devolver/{id}")
    public BeanPrestamo devolver(@PathVariable Long id) {
        return prestamoService.registrarDevolucion(id);
    }

    @PatchMapping("/rechazar/{id}")
    public BeanPrestamo rechazarPrestamo(@PathVariable Long id){
        return prestamoService.rechazarPrestamo(id);
    }
}
