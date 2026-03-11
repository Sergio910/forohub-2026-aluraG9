package aluracursos.forohub.api.controller;

import aluracursos.forohub.api.domain.usuario.DatosAutenticacion;
import aluracursos.forohub.api.domain.usuario.Usuario;
import aluracursos.forohub.api.infra.security.DatosTokenJWT;
import aluracursos.forohub.api.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class AutenticacionController {
    @Autowired
    private TokenService tokenService;

    @Autowired
    private AuthenticationManager manager;

    @PostMapping
    public ResponseEntity iniciarSesion(@RequestBody @Valid DatosAutenticacion datos) {
        try {
            var authenticationToken = new UsernamePasswordAuthenticationToken(datos.login(), datos.contrasena());
            var autenticacion = manager.authenticate(authenticationToken);

            //return ResponseEntity.ok().build(); //para que no de error
            //return ResponseEntity.ok(tokenService.generarToken((Usuario) autenticacion.getPrincipal()));

            var tokenJWT = tokenService.generarToken((Usuario) autenticacion.getPrincipal());
            return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
