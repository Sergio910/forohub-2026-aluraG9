package aluracursos.forohub.api.domain.usuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatosRegistroUsuario(
         @NotBlank String login,
         @NotBlank String contrasena,
         @NotBlank String nombre,
         @NotNull PerfilUsuario perfil) {
}
