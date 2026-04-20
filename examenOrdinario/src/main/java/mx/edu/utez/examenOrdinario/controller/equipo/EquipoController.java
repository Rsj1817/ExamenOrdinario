package mx.edu.utez.examenOrdinario.controller.equipo;

import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import mx.edu.utez.examenOrdinario.controller.equipo.dto.EquipoDTO;
import mx.edu.utez.examenOrdinario.model.equipo.Equipo;
import mx.edu.utez.examenOrdinario.service.equipo.EquipoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/equipos")
@RequiredArgsConstructor
public class EquipoController {

    private final EquipoService equipoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Equipo crearEquipo(@Valid @RequestBody EquipoDTO dto) {
        return equipoService.crearEquipo(dto);
    }

    @GetMapping
    public List<Equipo> obtenerEquipos() {
        return equipoService.obtenerEquipos();
    }

    @GetMapping("/disponibles")
    public List<Equipo> buscarEquipoDisponiblePorNombre(@RequestParam String nombre) {
        return equipoService.buscarEquipoDisponiblePorNombre(nombre);
    }
}
