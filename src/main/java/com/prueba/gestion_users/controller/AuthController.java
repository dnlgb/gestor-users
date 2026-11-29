package com.prueba.gestion_users.controller;

import com.prueba.gestion_users.service.UserService;
import com.prueba.gestion_users.dto.RegisterRequest;
import com.prueba.gestion_users.dto.UserResponse;
import com.prueba.gestion_users.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    //ResponseEntity representa la respuesta http q enviaremos
    //UsRes indica el tipo de objeto que tendrá la resp
    public ResponseEntity<UserResponse> register(
            @RequestBody RegisterRequest request) {

        User user = new User();
        user.setNombre(request.getNombre());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User registeredUser = userService.registerUser(user);

        //construye la respu
        UserResponse response = new UserResponse(
                registeredUser.getId(),
                registeredUser.getNombre(),
                registeredUser.getEmail()
        );
        //respuesta que recibira angular
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}