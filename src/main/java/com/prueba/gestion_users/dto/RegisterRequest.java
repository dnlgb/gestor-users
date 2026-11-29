package com.prueba.gestion_users.dto;
//Dtos son clases que definen que informacion entra o sale de la api
/*es un patrón de diseño que usa objetos simples para transportar datos
 entre capas o procesos de una aplicación, sin contener lógica de negocio*/

//esta clase representa los datos que Ang envia al bcknd
public class RegisterRequest {
private String nombre;
private String email;
    private String password;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
