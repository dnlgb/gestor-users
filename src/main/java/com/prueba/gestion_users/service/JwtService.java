
package com.prueba.gestion_users.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    // Clave secreta que se utiliza para firmar y verificar los JWT.
    private final SecretKey secretKey;

    private final long expiration;

    // Recibimos los valores configurados en application.properties.
    public JwtService(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration}") long expiration) {

        // Convertimos la clave secreta en una clave que pueda utilizar JJWT.
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes());

        // Guardamos el tiempo de expiración del token.
        this.expiration = expiration;
    }

    // Genera un JWT para el usuario que acaba de iniciar sesión.
    public String generateToken(String email) {

        return Jwts.builder()

                // Guardamos el correo del usuario dentro del token.
                .subject(email)

                // fecha y hora en que se genera el token.
                .issuedAt(new Date())


                .expiration(new Date(System.currentTimeMillis() + expiration))

                // Firmamos el token utilizando nuestra clave secreta.
                .signWith(secretKey)

                // Construimos el JWT y lo devolvemos como texto.
                .compact();
    }

    // Extrae el correo del usuario que está guardado en el JWT.
    public String extractEmail(String token) {

        return Jwts.parser()

                // Indicamos la clave que se utilizará para verificar la firma.
                .verifyWith(secretKey)

                // Construimos el parser.
                .build()

                // Procesamos el token y comprobamos su firma.
                .parseSignedClaims(token)

                // Obtenemos la información contenida en el token.
                .getPayload()

                // Recuperamos el correo guardado en subject.
                .getSubject();
    }

    // Comprueba si el token puede utilizarse.
    public boolean isTokenValid(String token) {

        try {

            extractEmail(token);


            return true;

        } catch (Exception e) {


            return false;
        }
    }
}
