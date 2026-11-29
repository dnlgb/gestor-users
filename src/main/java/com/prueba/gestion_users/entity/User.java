package com.prueba.gestion_users.entity;

import jakarta.persistence.*;

@Entity //representa la entidad de la db
@Table(name = "usuarios")
public class User {

    @Id //pk
    @GeneratedValue(strategy = GenerationType.IDENTITY)//sql genera id aut
    private Long id;

    private String nombre;
    private String email;
    private String password;

    public User() {
    }

    // Gttrs

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    // Sttrs

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}