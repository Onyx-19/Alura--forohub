package com.aluracursos.forohub.model.topicos;

import com.aluracursos.forohub.model.usuarios.DatosAutor;
import com.aluracursos.forohub.model.usuarios.Usuario;

import java.time.LocalDateTime;

public record DatosDetalleTopico(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        DatosAutor Autor,
        boolean status,
        String curso
) {


    public DatosDetalleTopico(Topicos topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                new DatosAutor(topico.getAutor()),
                topico.isStatus(),
                topico.getCurso()
        );
    }
}
