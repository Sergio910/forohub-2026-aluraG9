package aluracursos.forohub.api.domain.topico;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TopicoRepository extends JpaRepository<Topico, Long> {
    Page<Topico> findAll(Pageable paginacion);
    Page<Topico> findById(Long IdTopico, Pageable paginacion);
    boolean existsByTituloAndMensaje(String titulo, String mensaje);
}
