/**
 * Utilidad para manejo de tokens JWT
 * Generación, validación y extracción de información
 * 
 * @author Andres Felipe Corzo Angarita
 */
package com.gestorempresarial.security;

import io.jsonwebtoken.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.util.Date;

@Component
public class JwtUtil {
    
    @Value("${jwt.secret:gestorEmpresarialSecretKey2025}")
    private String SECRET_KEY;
    
    @Value("${jwt.expiration:86400000}")
    private Long EXPIRATION_TIME; // 24 horas en milisegundos
    
    /**
     * Genera un token JWT para el usuario
     * @param username Nombre de usuario
     * @return Token JWT generado
     */
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }
    
    /**
     * Extrae el nombre de usuario del token
     * @param token Token JWT
     * @return Nombre de usuario
     */
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }
    
    /**
     * Extrae la fecha de expiración del token
     * @param token Token JWT
     * @return Fecha de expiración
     */
    public Date extractExpiration(String token) {
        return extractAllClaims(token).getExpiration();
    }
    
    /**
     * Extrae todos los claims del token
     * @param token Token JWT
     * @return Claims del token
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
    }
    
    /**
     * Verifica si el token ha expirado
     * @param token Token JWT
     * @return true si expiró, false en caso contrario
     */
    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }
    
    /**
     * Valida el token verificando que el username coincida y no esté expirado
     * @param token Token JWT
     * @param username Nombre de usuario esperado
     * @return true si es válido, false en caso contrario
     */
    public Boolean validateToken(String token, String username) {
        final String extractedUsername = extractUsername(token);
        return (extractedUsername.equals(username) && !isTokenExpired(token));
    }
    
    /**
     * Verifica si el token es válido (sin validar username)
     * @param token Token JWT
     * @return true si es válido, false en caso contrario
     */
    public Boolean isTokenValid(String token) {
        try {
            extractAllClaims(token);
            return !isTokenExpired(token);
        } catch (Exception e) {
            return false;
        }
    }
}