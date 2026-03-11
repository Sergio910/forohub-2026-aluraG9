package aluracursos.forohub.api.domain.usuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatosActualizacionUsuario(
        @NotNull Long id,
        @NotBlank String nombre,
        @NotNull PerfilUsuario perfil
) {
}
