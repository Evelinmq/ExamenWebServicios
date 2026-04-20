package mx.edu.utez.examen.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import mx.edu.utez.examen.model.equipo.BeanEquipo;
import mx.edu.utez.examen.model.usuario.BeanUsuario;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PrestamoDTO {
    private BeanUsuario usuario;
    private BeanEquipo equipo;

}
