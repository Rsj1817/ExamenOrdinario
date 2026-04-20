package mx.edu.utez.examenOrdinario.service.prestamo;

import java.util.List;
import java.util.Set;

import lombok.RequiredArgsConstructor;
import mx.edu.utez.examenOrdinario.controller.prestamo.dto.PrestamoDTO;
import mx.edu.utez.examenOrdinario.model.equipo.Equipo;
import mx.edu.utez.examenOrdinario.model.equipo.EquipoRepository;
import mx.edu.utez.examenOrdinario.model.prestamo.EstadoPrestamo;
import mx.edu.utez.examenOrdinario.model.prestamo.Prestamo;
import mx.edu.utez.examenOrdinario.model.prestamo.PrestamoRepository;
import mx.edu.utez.examenOrdinario.model.usuario.Usuario;
import mx.edu.utez.examenOrdinario.model.usuario.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class PrestamoService {

    private static final Set<EstadoPrestamo> ESTADOS_ACTIVOS = Set.of(
            EstadoPrestamo.SOLICITADO,
            EstadoPrestamo.APROBADO
    );

    private final PrestamoRepository prestamoRepository;
    private final UsuarioRepository usuarioRepository;
    private final EquipoRepository equipoRepository;

    @Transactional
    public Prestamo solicitarPrestamo(PrestamoDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
        Equipo equipo = equipoRepository.findById(dto.getEquipoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipo no encontrado"));

        Prestamo prestamo = new Prestamo();
        prestamo.setFechaSolicitud(dto.getFechaSolicitud());
        prestamo.setFechaDevolucion(dto.getFechaDevolucion());
        prestamo.setUsuario(usuario);
        prestamo.setEquipo(equipo);

        long prestamosActivos = prestamoRepository.countByUsuarioIdAndEstadoIn(usuario.getId(), ESTADOS_ACTIVOS);
        boolean prestamoValido = usuario.isActivo() && equipo.isDisponible() && prestamosActivos < 2;
        prestamo.setEstado(prestamoValido ? EstadoPrestamo.SOLICITADO : EstadoPrestamo.RECHAZADO);

        return prestamoRepository.save(prestamo);
    }

    @Transactional
    public Prestamo aprobarPrestamo(Long idPrestamo) {
        Prestamo prestamo = buscarPrestamo(idPrestamo);
        if (prestamo.getEstado() != EstadoPrestamo.SOLICITADO) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Solo se pueden aprobar prestamos solicitados");
        }

        prestamo.setEstado(EstadoPrestamo.APROBADO);
        prestamo.getEquipo().setDisponible(false);
        equipoRepository.save(prestamo.getEquipo());
        return prestamoRepository.save(prestamo);
    }

    @Transactional
    public Prestamo registrarDevolucion(Long idPrestamo) {
        Prestamo prestamo = buscarPrestamo(idPrestamo);
        prestamo.setEstado(EstadoPrestamo.DEVUELTO);
        prestamo.getEquipo().setDisponible(true);
        equipoRepository.save(prestamo.getEquipo());
        return prestamoRepository.save(prestamo);
    }

    @Transactional
    public Prestamo rechazarPrestamo(Long idPrestamo) {
        Prestamo prestamo = buscarPrestamo(idPrestamo);
        if (prestamo.getEstado() != EstadoPrestamo.SOLICITADO) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Solo se pueden rechazar prestamos solicitados");
        }

        prestamo.setEstado(EstadoPrestamo.RECHAZADO);
        return prestamoRepository.save(prestamo);
    }

    @Transactional(readOnly = true)
    public List<Prestamo> obtenerPrestamos() {
        return prestamoRepository.findAll();
    }

    private Prestamo buscarPrestamo(Long idPrestamo) {
        return prestamoRepository.findById(idPrestamo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Prestamo no encontrado"));
    }
}
