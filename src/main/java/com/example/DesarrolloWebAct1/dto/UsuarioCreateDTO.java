package com.example.DesarrolloWebAct1.dto;

public class UsuarioCreateDTO {
    
    private String nombre;
    private String apellido;
    private String user;
    private String password;

    public UsuarioCreateDTO() {
    }

    public UsuarioCreateDTO(String nombre, String apellido, String user, String password) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.user = user;
        this.password = password;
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

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
