package com.prueba.gestion_users.config;
import com.prueba.gestion_users.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
public class JwtAuthenticationFilter extends OncePerRequestFilter { //oncerper permite ejecutar nuestro filtro una vez por peticion
//revisa las peticiones que llegan al server
        private final JwtService jwtService;

        public JwtAuthenticationFilter(JwtService jwtService) {
            this.jwtService = jwtService;
        }

        @Override
        protected void doFilterInternal(
                HttpServletRequest request,
                HttpServletResponse response,
                FilterChain filterChain
        ) throws ServletException, IOException {

            // recibe el encabezado donde viene el jwt
            String authHeader = request.getHeader("Authorization");

            // El token debe venir acompañado de la palabra Bearer.
            if (authHeader != null && authHeader.startsWith("Bearer ")) {

                // Quitamos "Bearer " para quedarnos solamente con el JWT.
                String token = authHeader.substring(7);

                // Revisamos que el token sea válido antes de usarlo.
                if (jwtService.isTokenValid(token)) {

                    // Recuperamos el correo que guardamos dentro del token.
                    String email = jwtService.extractEmail(token);

                    // creamos el objeto que representa al user autentcdo
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    email,
                                    null,
                                    java.util.Collections.emptyList()
                            );

                    // Guardamos el usuario autenticado para que Spring pueda reconocerlo.
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }

            // Dejamos que la petición continúe hacia el siguiente filtro.
            filterChain.doFilter(request, response);
        }
    }

