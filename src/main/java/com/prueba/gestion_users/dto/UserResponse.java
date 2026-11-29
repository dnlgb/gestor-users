package com.prueba.gestion_users.dto;
//lo que se devolvera al front
public class UserResponse {
    private Long id;
    private String nombre;
    private String email;

    public UserResponse(Long id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }
}
