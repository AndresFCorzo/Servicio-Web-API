/**
 * DTO para solicitud de login
 * Recibe las credenciales del usuario
 * 
 * @author Andres Felipe Corzo Angarita
 */
package com.gestorempresarial.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;

@Data
public class LoginRequestDTO {
    
    @NotBlank(message = "El nombre de usuario es obligatorio")
    private String username;
    
    @NotBlank(message = "La contraseña es obligatoria")
    private String password;
}