package mx.edu.utez.examenOrdinario.controller.equipo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.utez.examenOrdinario.model.equipo.TipoEquipo;

@NoArgsConstructor
@Getter
@Setter
public class EquipoDTO {

    @NotBlank
    private String nombre;

    @NotNull
    private TipoEquipo tipo;

    private boolean disponible = true;
}
