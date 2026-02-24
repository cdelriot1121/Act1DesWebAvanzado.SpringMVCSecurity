package com.example.DesarrolloWebAct1.security;

import com.example.DesarrolloWebAct1.entities.Usuario;
import com.example.DesarrolloWebAct1.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Carga un usuario por su username desde la base de datos
     * Este m\u00e9todo es usado por Spring Security para autenticar
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Buscar el usuario en la base de datos
        Usuario usuario = usuarioRepository.findByUser(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        // Retornar un UserDetails con el usuario y su contrase\u00f1a codificada
        return User.builder()
            .username(usuario.getUser())
            .password(usuario.getPassword()) // La contrase\u00f1a ya est\u00e1 codificada en la BD
            .authorities(new ArrayList<>())  // Sin roles espec\u00edficos para mantenerlo simple
            .build();
    }
}
