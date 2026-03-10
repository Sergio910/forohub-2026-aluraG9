package aluracursos.forohub.api.domain.topico.dto;

import aluracursos.forohub.api.domain.topico.StatusTopico;
import aluracursos.forohub.api.domain.topico.Topico;

import java.time.LocalDateTime;

public record DatosDetalleTopico(Long id,
                                 String titulo,
                                 String mensaje,
                                 LocalDateTime fechaDeCreacion,
                                 StatusTopico status,
                                 String autor,
                                 String curso) {
    public DatosDetalleTopico(Topico topico){
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaDeCreacion(),
                topico.getStatus(),
                topico.getAutor(),
                topico.getCurso()
        );
    }
}
