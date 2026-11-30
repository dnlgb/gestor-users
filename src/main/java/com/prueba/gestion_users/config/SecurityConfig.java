package com.prueba.gestion_users.config;

import com.prueba.gestion_users.service.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//reglas de seguridad de la app
@Configuration
public class SecurityConfig {

    @Bean // Define la configuración de seguridad de las peticiones HTTP.
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtService jwtService
    ) throws Exception {

        // Creamos nuestro filtro, que se encargará de revisar el JWT
        // que llega en las peticiones.
        JwtAuthenticationFilter jwtFilter =
                new JwtAuthenticationFilter(jwtService);

        return http
                //
                .csrf(AbstractHttpConfigurer::disable)

                //definimos las rutas que se pueden usar sin iniciar sesion
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/auth/register",
                                "/api/auth/login",
                                "/error"
                        ).permitAll()
                        //rutas diferente a las de arriba requieren auth
                        .anyRequest().authenticated()
                )

                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                )
                // Si una petición requiere autenticación y no está autenticada,
                // respondemos con el estado HTTP 401 (Unauthorized).
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(
                                new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)
                        )
                )

                .build();
    }
}