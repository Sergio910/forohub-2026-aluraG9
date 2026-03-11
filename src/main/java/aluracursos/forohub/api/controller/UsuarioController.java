package aluracursos.forohub.api.controller;

import aluracursos.forohub.api.domain.ValidationException;
import aluracursos.forohub.api.domain.usuario.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional // transacciones dentro de DB
    @PostMapping // atiende llamadas post
    //public void registrar(@RequestBody @Valid DatosRegistroUsuario datos){
    // ResponseEntity: respondiendo con código HTTP
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroUsuario datos, UriComponentsBuilder uriBuilder){

        //System.out.println(datos);
        //repository.save(new Usuario(datos));
        var usuario = new Usuario(datos);
        //febrero 6 2026
        usuario.setContrasena(passwordEncoder.encode(datos.contrasena()));
        repository.save(usuario);
        var uri = uriBuilder.path("/usuarios/{id}").buildAndExpand(usuario.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosDetalleUsuario(usuario));
    }

    @GetMapping
    //public Page<DatosListaUsuario> listar(@PageableDefault(page = 0, size = 10, sort = { "nombre" }) Pageable paginacion) {
    public ResponseEntity<Page<DatosListaUsuario>> listar(@PageableDefault(size=10,sort={ "nombre" }) Pageable paginacion) {
        //return repository.findAll(paginacion).map(DatosListaUsuario::new);
        //
        var page = repository.findAll(paginacion).map(DatosListaUsuario::new);
        return ResponseEntity.ok(page);
    }

    @Transactional
    @PutMapping
    //public void actualizar(@RequestBody @Valid DatosActualizacionUsuario datos) {
    public ResponseEntity actualizar(@RequestBody @Valid DatosActualizacionUsuario datos) {
        var optionalUsuario = repository.findById(datos.id());
        //if (!repository.isPresent(datos.id())) {
        if (!optionalUsuario.isPresent()) {
            throw new ValidationException("Usuario no existe");
        }
        //var usuario = repository.getReferenceById(datos.id());
        var usuario = optionalUsuario.get();
        usuario.actualizarInformaciones(datos);
        return ResponseEntity.ok(new DatosDetalleUsuario(usuario));
    }

    @Transactional
    @DeleteMapping("/{id}")
    //public void eliminar(@PathVariable Long id){
    public ResponseEntity eliminar(@PathVariable Long id){
        var optionalUsuario = repository.findById(id);
        //if (!repository.isPresent(id)) {
        if(!optionalUsuario.isPresent()) {
            throw new ValidationException("Usuario no existe");
        }
        //repository.delete(optionalUsuario.get());
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    //public void detallar(@PathVariable  Long id){
    public ResponseEntity detallar(@PathVariable  Long id){
        //repository.findById(id);
        //var usuario = repository.getReferenceById(id);
        var usuario = repository.findById(id)
                .orElseThrow(() -> new ValidationException("Usuario no existe"));
        return ResponseEntity.ok(new DatosDetalleUsuario(usuario));
    }
}
