package com.aluracursos.forohub.model.usuarios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    UserDetails findByUser(String user);

//    Object findByUser(String subject);

    record DatosAutenticacion(
            String user,
            String password
    ) {
    }
}
