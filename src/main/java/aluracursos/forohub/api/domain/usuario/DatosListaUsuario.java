package aluracursos.forohub.api.domain.usuario;

public record DatosListaUsuario(
                  Long id,
                  String login,
                  String nombre,
                  PerfilUsuario perfil
) {
    public DatosListaUsuario(Usuario usuario) {
        this(
                usuario.getId(),
                usuario.getLogin(),
                usuario.getNombre(),
                usuario.getPerfil()
        );
    }
}
