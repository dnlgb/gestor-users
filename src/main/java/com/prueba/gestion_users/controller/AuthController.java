package com.prueba.gestion_users.controller;

import com.prueba.gestion_users.service.UserService;
import com.prueba.gestion_users.dto.RegisterRequest;
import com.prueba.gestion_users.dto.UserResponse;
import com.prueba.gestion_users.dto.LoginRequest;
import com.prueba.gestion_users.dto.LoginResponse;
import com.prueba.gestion_users.service.JwtService;
import com.prueba.gestion_users.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(UserService userService, JwtService jwtService) {

        this.userService = userService;
        this.jwtService = jwtService;
    }
;
    @PostMapping("/register") //endpoint
    //ResponseEntity representa la respuesta http q enviaremos
    //UsRes indica el tipo de objeto que tendrá la resp
    public ResponseEntity<UserResponse> register(
            @Valid @RequestBody RegisterRequest request) {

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
    @PostMapping("/login") //endpoint
    public ResponseEntity<LoginResponse> login(
           @Valid @RequestBody LoginRequest request) { //recibe las credencials

        User user = userService.loginUser( //las verifica
                request.getEmail(),
                request.getPassword()
        );

        String token = jwtService.generateToken(user.getEmail());

        LoginResponse response = new LoginResponse(token);

        return ResponseEntity.ok(response); //Devolvemos HTTP 200 pk.
    }
}