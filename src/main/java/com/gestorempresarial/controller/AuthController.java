/**
 * Controlador REST para autenticación
 * Endpoints: /api/auth/login, /api/auth/register
 * 
 * @author Andres Felipe Corzo Angarita
 */
package com.gestorempresarial.controller;

import com.gestorempresarial.dto.AuthResponseDTO;
import com.gestorempresarial.dto.LoginRequestDTO;
import com.gestorempresarial.dto.RegisterRequestDTO;
import com.gestorempresarial.model.Usuario;
import com.gestorempresarial.security.JwtUtil;
import com.gestorempresarial.service.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.gestorempresarial.repository.UsuarioRepository;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AuthController {
    
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserDetailsServiceImpl userDetailsService;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    
    /**
     * Endpoint para autenticación de usuarios (login)
     * POST /api/auth/login
     * 
     * @param loginRequest Credenciales del usuario (username y password)
     * @return ResponseEntity con mensaje de éxito o error
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequestDTO loginRequest) {
        try {
            // Autenticar al usuario
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.getUsername(),
                    loginRequest.getPassword()
                )
            );
            
            // Establecer autenticación en el contexto
            SecurityContextHolder.getContext().setAuthentication(authentication);
            
            // Cargar detalles del usuario
            UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequest.getUsername());
            
            // Generar token JWT
            String token = jwtUtil.generateToken(userDetails.getUsername());
            
            // Obtener usuario de BD para datos adicionales
            Usuario usuario = usuarioRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            
            // Actualizar último acceso
            usuario.setUltimoAcceso(LocalDateTime.now());
            usuarioRepository.save(usuario);
            
            // Construir respuesta exitosa
            AuthResponseDTO response = new AuthResponseDTO(
                token,
                usuario.getId(),
                usuario.getUsername(),
                usuario.getEmail(),
                usuario.getRol()
            );
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            // Construir respuesta de error
            AuthResponseDTO errorResponse = new AuthResponseDTO("Credenciales inválidas");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
        }
    }
    
    /**
     * Endpoint para registro de nuevos usuarios
     * POST /api/auth/register
     * 
     * @param registerRequest Datos del nuevo usuario
     * @return ResponseEntity con mensaje de éxito o error
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequestDTO registerRequest) {
        try {
            // Validar si el username ya existe
            if (usuarioRepository.existsByUsername(registerRequest.getUsername())) {
                Map<String, String> error = new HashMap<>();
                error.put("mensaje", "El nombre de usuario '" + registerRequest.getUsername() + "' ya está registrado");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
            }
            
            // Validar si el email ya existe
            if (usuarioRepository.existsByEmail(registerRequest.getEmail())) {
                Map<String, String> error = new HashMap<>();
                error.put("mensaje", "El email '" + registerRequest.getEmail() + "' ya está registrado");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
            }
            
            // Crear nuevo usuario
            Usuario nuevoUsuario = new Usuario();
            nuevoUsuario.setUsername(registerRequest.getUsername());
            nuevoUsuario.setEmail(registerRequest.getEmail());
            nuevoUsuario.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
            nuevoUsuario.setRol("USER");
            nuevoUsuario.setActivo(true);
            nuevoUsuario.setFechaRegistro(LocalDateTime.now());
            
            usuarioRepository.save(nuevoUsuario);
            
            // Construir respuesta exitosa
            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Usuario registrado exitosamente");
            response.put("username", nuevoUsuario.getUsername());
            response.put("email", nuevoUsuario.getEmail());
            response.put("id", nuevoUsuario.getId());
            
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", "Error al registrar usuario: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
    
    /**
     * Endpoint para verificar si un usuario está autenticado
     * GET /api/auth/verify
     */
    @GetMapping("/verify")
    public ResponseEntity<?> verify() {
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Token válido");
        return ResponseEntity.ok(response);
    }
    
    /**
     * Endpoint para logout
     * POST /api/auth/logout
     */
    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Sesión cerrada exitosamente");
        return ResponseEntity.ok(response);
    }
}