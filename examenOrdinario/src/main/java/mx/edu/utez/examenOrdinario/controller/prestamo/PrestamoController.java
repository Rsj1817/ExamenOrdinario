package mx.edu.utez.examenOrdinario.controller.prestamo;

import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import mx.edu.utez.examenOrdinario.controller.prestamo.dto.PrestamoDTO;
import mx.edu.utez.examenOrdinario.model.prestamo.Prestamo;
import mx.edu.utez.examenOrdinario.service.prestamo.PrestamoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/prestamos")
@RequiredArgsConstructor
public class PrestamoController {

    private final PrestamoService prestamoService;

    @PostMapping("/solicitar")
    @ResponseStatus(HttpStatus.CREATED)
    public Prestamo solicitarPrestamo(@Valid @RequestBody PrestamoDTO dto) {
        return prestamoService.solicitarPrestamo(dto);
    }

    @PutMapping("/{idPrestamo}/aprobar")
    public Prestamo aprobarPrestamo(@PathVariable Long idPrestamo) {
        return prestamoService.aprobarPrestamo(idPrestamo);
    }

    @PutMapping("/{idPrestamo}/devolucion")
    public Prestamo registrarDevolucion(@PathVariable Long idPrestamo) {
        return prestamoService.registrarDevolucion(idPrestamo);
    }

    @PutMapping("/{idPrestamo}/rechazar")
    public Prestamo rechazarPrestamo(@PathVariable Long idPrestamo) {
        return prestamoService.rechazarPrestamo(idPrestamo);
    }

    @GetMapping
    public List<Prestamo> obtenerPrestamos() {
        return prestamoService.obtenerPrestamos();
    }
}
