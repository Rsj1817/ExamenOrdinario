package mx.edu.utez.examenOrdinario.service.usuario;

import java.util.List;

import lombok.RequiredArgsConstructor;
import mx.edu.utez.examenOrdinario.controller.usuario.dto.UsuarioDTO;
import mx.edu.utez.examenOrdinario.model.usuario.Usuario;
import mx.edu.utez.examenOrdinario.model.usuario.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public Usuario crearUsuario(UsuarioDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setTipoUsuario(dto.getTipoUsuario());
        usuario.setActivo(dto.isActivo());
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> obtenerUsuarios() {
        return usuarioRepository.findAll();
    }
}
