package aluracursos.forohub.api.controller;

import aluracursos.forohub.api.domain.*;
import aluracursos.forohub.api.domain.topico.*;
import aluracursos.forohub.api.domain.topico.dto.DatosActualizacionTopico;
import aluracursos.forohub.api.domain.topico.dto.DatosRegistroTopico;
import aluracursos.forohub.api.domain.topico.dto.DatosTopico;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/topicos")
public class TopicoController {
    @Autowired
    private TopicoRepository repositorio;

    @GetMapping
    public Page<DatosTopico> listar(@PageableDefault(size=10,sort={ "fechaDeCreacion" }) Pageable paginacion){
        return repositorio.findAll(paginacion).map(DatosTopico::new);
        }

    @Transactional
    @PostMapping
    public void registrar(@RequestBody @Valid DatosRegistroTopico datos){
        repositorio.save(new Topico(datos));
    }

    @GetMapping("/{id}")
    public void detallar(@PathVariable  Long id){
        repositorio.findById(id)
                .orElseThrow(() -> new ValidationException("Topico no existe"));
    }

    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity<DatosTopico> actualizar(@PathVariable Long id, @RequestBody @Valid DatosActualizacionTopico datos) {

        var optionalTopico = repositorio.findById(id);

        if (!optionalTopico.isPresent()) {
            throw new ValidationException("Tópico no existe");
        }

        var topico = optionalTopico.get();

        // si cambian los datos validar duplicado:
        if (!topico.getTitulo().equals(datos.titulo()) ||
                !topico.getMensaje().equals(datos.mensaje())) {

            if (repositorio.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
                throw new ValidationException("Tópico duplicado");
            }
        }
        topico.actualizarInformaciones(datos);
        return ResponseEntity.ok(new DatosTopico(topico));
    }

    @Transactional
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        var optionalTopico = repositorio.findById(id);
        if(!optionalTopico.isPresent()) {
            throw new ValidationException("Tópico no existe");
        }
                repositorio.deleteById(id);
          }
}

