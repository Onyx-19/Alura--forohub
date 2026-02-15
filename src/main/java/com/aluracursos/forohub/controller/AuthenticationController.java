package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.model.usuarios.Usuario;
import com.aluracursos.forohub.model.usuarios.UsuarioRepository;
import com.aluracursos.forohub.security.DatosTokenJWT;
import com.aluracursos.forohub.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/login")
public class AuthenticationController {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private AuthenticationManager manager;

    @PostMapping
    public ResponseEntity iniciarSesion (@RequestBody @Valid UsuarioRepository.DatosAutenticacion datos){
        var autenticacionToken = new UsernamePasswordAuthenticationToken(datos.user(), datos.password());
        var autentication = manager.authenticate(autenticacionToken);

        var tokenJWT = tokenService.generarToken((Usuario) autentication.getPrincipal());

        return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));
    }
}