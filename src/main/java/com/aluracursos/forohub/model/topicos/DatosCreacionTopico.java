package com.aluracursos.forohub.model.topicos;

import com.aluracursos.forohub.model.usuarios.Usuario;

import java.time.LocalDateTime;

public record DatosCreacionTopico(
        String titulo,
        String mensaje,
        String curso
) {

}
