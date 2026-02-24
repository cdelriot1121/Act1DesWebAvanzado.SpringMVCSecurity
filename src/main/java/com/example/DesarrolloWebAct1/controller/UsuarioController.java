package com.example.DesarrolloWebAct1.controller;

import com.example.DesarrolloWebAct1.dto.NombreCompletoDTO;
import com.example.DesarrolloWebAct1.dto.UsuarioCreateDTO;
import com.example.DesarrolloWebAct1.dto.UsuarioResponseDTO;
import com.example.DesarrolloWebAct1.entities.Usuario;
import com.example.DesarrolloWebAct1.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    /**
     * 1. Crear usuario - Requiere autenticación
     * POST /api/usuarios
     * Retorna nombre y apellido en mayusculas
     */
    @PostMapping("/usuarios")
    public ResponseEntity<UsuarioResponseDTO> crearUsuario(@RequestBody UsuarioCreateDTO usuarioDTO) {
        UsuarioResponseDTO response = usuarioService.crearUsuario(usuarioDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * 2. Obtener todos los usuarios - Sin autenticación
     * GET /api/usuarios
     */
    @GetMapping("/usuarios")
    public ResponseEntity<List<Usuario>> obtenerTodosLosUsuarios() {
        List<Usuario> usuarios = usuarioService.obtenerTodosLosUsuarios();
        return new ResponseEntity<>(usuarios, HttpStatus.OK);
    }

    /**
    
    GET /api/usuarios/{id}
     */
    @GetMapping("/usuarios/{id}")
    public ResponseEntity<Usuario> obtenerUsuarioPorId(@PathVariable Long id) {
        Optional<Usuario> usuario = usuarioService.obtenerUsuarioPorId(id);
        return usuario.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                      .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * 4. Endpoint con parámetros - Sin autenticación
     * GET /api/params?nombre=xxx&apellido=yyy
     * Busca el usuario en la BD y retorna {"nombreCompleto": "xxx yyy"}
     */
    @GetMapping("/params")
    public ResponseEntity<NombreCompletoDTO> obtenerNombreCompleto(
            @RequestParam String nombre,
            @RequestParam String apellido) {
        
        // Buscar el usuario en la base de datos
        Optional<Usuario> usuario = usuarioService.buscarPorNombreYApellido(nombre, apellido);
        
        if (usuario.isPresent()) {
            // Si existe, retornar el nombre completo
            String nombreCompleto = usuario.get().getNombre() + " " + usuario.get().getApellido();
            NombreCompletoDTO response = new NombreCompletoDTO(nombreCompleto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            // Si no existe, retornar 404
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
