package com.example.DesarrolloWebAct1.service;

import com.example.DesarrolloWebAct1.dto.UsuarioCreateDTO;
import com.example.DesarrolloWebAct1.dto.UsuarioResponseDTO;
import com.example.DesarrolloWebAct1.entities.Usuario;
import com.example.DesarrolloWebAct1.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Crea un nuevo usuario y retorna el DTO con nombre y apellido en may\u00fasculas
     */
    public UsuarioResponseDTO crearUsuario(UsuarioCreateDTO dto) {
        
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setApellido(dto.getApellido());
        usuario.setUser(dto.getUser());
        
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));

        
        usuarioRepository.save(usuario);

        
        return new UsuarioResponseDTO(
            usuario.getNombre().toUpperCase(),
            usuario.getApellido().toUpperCase()
        );
    }

    
    public List<Usuario> obtenerTodosLosUsuarios() {
        return usuarioRepository.findAll();
    }

    
    public Optional<Usuario> obtenerUsuarioPorId(Long id) {
        return usuarioRepository.findById(id);
    }
    
    /**
     * Busca un usuario por nombre y apellido
     */
    public Optional<Usuario> buscarPorNombreYApellido(String nombre, String apellido) {
        return usuarioRepository.findByNombreAndApellido(nombre, apellido);
    }
}
