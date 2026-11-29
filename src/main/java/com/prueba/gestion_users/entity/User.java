package com.prueba.gestion_users.entity;

import jakarta.persistence.*;

@Entity //representa entidad de la DB
@Table(name = "usuarios")
public class User {
    @Id //lave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) //sql genera el id aut
    private Long id;
    private String name;
    private String email;
    private String password;

    public User() {
        //gettrs nd settrs
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
