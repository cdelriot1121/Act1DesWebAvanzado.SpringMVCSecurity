package com.example.DesarrolloWebAct1.dto;

public class UsuarioResponseDTO {
    
    private String nombre;
    private String apellido;

    public UsuarioResponseDTO() {
    }

    public UsuarioResponseDTO(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
}
