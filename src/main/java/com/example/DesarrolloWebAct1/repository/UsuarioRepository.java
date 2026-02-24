package com.example.DesarrolloWebAct1.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.DesarrolloWebAct1.entities.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // Método para buscar usuario por username (necesario para Spring Security)
    Optional<Usuario> findByUser(String user);
    
    // Método para buscar usuario por nombre y apellido
    Optional<Usuario> findByNombreAndApellido(String nombre, String apellido);
}
