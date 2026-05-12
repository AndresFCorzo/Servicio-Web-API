/**
 * DTO para respuesta de autenticación
 * Contiene el token JWT y datos del usuario
 * 
 * @author Andres Felipe Corzo Angarita
 */
package com.gestorempresarial.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponseDTO {
    
    private String token;
    private String type = "Bearer";
    private Long id;
    private String username;
    private String email;
    private String rol;
    private String mensaje;
    
    /**
     * Constructor para respuesta de error
     * @param mensaje Mensaje de error
     */
    public AuthResponseDTO(String mensaje) {
        this.mensaje = mensaje;
    }
    
    /**
     * Constructor para respuesta exitosa
     * @param token Token JWT
     * @param id ID del usuario
     * @param username Nombre de usuario
     * @param email Correo electrónico
     * @param rol Rol del usuario
     */
    public AuthResponseDTO(String token, Long id, String username, String email, String rol) {
        this.token = token;
        this.type = "Bearer";
        this.id = id;
        this.username = username;
        this.email = email;
        this.rol = rol;
        this.mensaje = "Autenticación satisfactoria";
    }
}