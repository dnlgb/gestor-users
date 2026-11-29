package com.prueba.gestion_users.controller;

import com.prueba.gestion_users.dto.UserResponse;
import com.prueba.gestion_users.entity.User;
import com.prueba.gestion_users.repository.UserRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/profile") //crea el endP get

    public ResponseEntity<UserResponse> getProfile(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        UserResponse response = new UserResponse(
                user.getId(),
                user.getNombre(),
                user.getEmail()
        );

        return ResponseEntity.ok(response);
    }

}
