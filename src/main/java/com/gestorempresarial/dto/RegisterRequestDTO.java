/**
 * DTO para solicitud de registro
 * Recibe los datos para crear un nuevo usuario
 * 
 * @author Andres Felipe Corzo Angarita
 */
package com.gestorempresarial.dto;

import lombok.Data;
import javax.validation.constraints.*;

@Data
public class RegisterRequestDTO {
    
    @NotBlank(message = "El nombre de usuario es obligatorio")
    @Size(min = 3, max = 50, message = "El nombre de usuario debe tener entre 3 y 50 caracteres")
    private String username;
    
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email debe tener un formato válido")
    private String email;
    
    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    private String password;
}