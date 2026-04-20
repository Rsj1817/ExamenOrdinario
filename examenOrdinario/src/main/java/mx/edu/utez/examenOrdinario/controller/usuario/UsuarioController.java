package mx.edu.utez.examenOrdinario.controller.usuario;

import java.util.List;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mx.edu.utez.examenOrdinario.controller.usuario.dto.UsuarioDTO;
import mx.edu.utez.examenOrdinario.model.usuario.Usuario;
import mx.edu.utez.examenOrdinario.service.usuario.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario crearUsuario(@Valid @RequestBody UsuarioDTO dto) {
        return usuarioService.crearUsuario(dto);
    }

    @GetMapping
    public List<Usuario> obtenerUsuarios() {
        return usuarioService.obtenerUsuarios();
    }
}
