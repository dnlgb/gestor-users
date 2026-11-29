package com.prueba.gestion_users.service;

import com.prueba.gestion_users.entity.User;
import com.prueba.gestion_users.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository; //consultar y guarddar users
    private final PasswordEncoder passwordEncoder;//cifra contrsenas

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new IllegalArgumentException("El correo electrónico ya está registrado");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }
    public User loginUser(String email, String password) {

        User user = userRepository.findByEmail(email) //busca al usuario
                .orElseThrow(() -> new IllegalArgumentException("Correo o contraseña incorrectos"));

        if (!passwordEncoder.matches(password, user.getPassword())) { //compara las contrasenas
            throw new IllegalArgumentException("Correo o contraseña incorrectos");
        }
        return user;
    }
}
