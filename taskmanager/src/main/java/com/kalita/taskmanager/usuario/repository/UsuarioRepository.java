package com.kalita.taskmanager.usuario.repository;

import com.kalita.taskmanager.usuario.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}

