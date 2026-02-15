package com.aluracursos.forohub.model.topicos;

import com.aluracursos.forohub.model.usuarios.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class CreacionTopico {

    @Autowired
    private TopicosRepository repository;

    public Topicos creacion (DatosCreacionTopico datos) {
        var autenticacion = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = (Usuario) autenticacion.getPrincipal();

        var topico = new Topicos(datos.titulo(), datos.mensaje(), LocalDateTime.now(), usuario, true, datos.curso());
        return repository.save(topico);
    }
}
