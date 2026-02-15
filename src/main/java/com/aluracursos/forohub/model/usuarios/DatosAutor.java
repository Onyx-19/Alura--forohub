package com.aluracursos.forohub.model.usuarios;

public record DatosAutor(
        Long id,
        String username
) {
    public DatosAutor(Usuario usuario) {
        this(usuario.getId(), usuario.getUsername());
    }
}