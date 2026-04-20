package mx.edu.utez.examen.model.prestamo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import mx.edu.utez.examen.model.equipo.BeanEquipo;
import mx.edu.utez.examen.model.usuario.BeanUsuario;

import java.time.LocalDate;

@Entity
@Table(name = "prestamo")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BeanPrestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
            private Long id;

    private LocalDate fechaSolicitud;
    private LocalDate fechaDevolucion;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private BeanUsuario usuario;

    @ManyToOne
    @JoinColumn(name = "equipo_id")
            private BeanEquipo equipo;

    @Enumerated(EnumType.STRING)
            private EstadoPrestamo estado;
}
