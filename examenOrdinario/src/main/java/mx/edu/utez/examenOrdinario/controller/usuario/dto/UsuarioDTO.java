package mx.edu.utez.examenOrdinario.controller.usuario.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.utez.examenOrdinario.model.usuario.TipoUsuario;

@NoArgsConstructor
@Getter
@Setter
public class UsuarioDTO {

    @NotBlank
    private String nombre;

    @Email
    @NotBlank
    private String email;

    @NotNull
    private TipoUsuario tipoUsuario;

    private boolean activo = true;
}
