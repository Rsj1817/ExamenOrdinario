package mx.edu.utez.examenOrdinario.service.equipo;

import java.util.List;
import lombok.RequiredArgsConstructor;
import mx.edu.utez.examenOrdinario.controller.equipo.dto.EquipoDTO;
import mx.edu.utez.examenOrdinario.model.equipo.Equipo;
import mx.edu.utez.examenOrdinario.model.equipo.EquipoRepository;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class EquipoService {

    private final EquipoRepository equipoRepository;

    public Equipo crearEquipo(EquipoDTO dto) {
        Equipo equipo = new Equipo();
        equipo.setNombre(dto.getNombre());
        equipo.setTipo(dto.getTipo());
        equipo.setDisponible(dto.isDisponible());
        return equipoRepository.save(equipo);
    }

    public List<Equipo> obtenerEquipos() {
        return equipoRepository.findAll();
    }

    public List<Equipo> buscarEquipoDisponiblePorNombre(String nombre) {
        return equipoRepository.findByDisponibleTrueAndNombreContainingIgnoreCase(nombre);
    }
}
