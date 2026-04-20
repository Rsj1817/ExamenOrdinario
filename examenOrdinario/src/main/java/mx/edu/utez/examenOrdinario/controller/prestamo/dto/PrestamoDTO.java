package mx.edu.utez.examenOrdinario.controller.prestamo.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class PrestamoDTO {

    @NotNull
    private LocalDate fechaSolicitud;

    @FutureOrPresent
    private LocalDate fechaDevolucion;

    @NotNull
    private Long usuarioId;

    @NotNull
    private Long equipoId;
}
