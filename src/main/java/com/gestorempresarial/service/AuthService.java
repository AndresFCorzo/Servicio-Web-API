/**
 * Servicio de autenticación
 * Implementa la lógica de negocio para registro y login
 * 
 * @author Andres Felipe Corzo Angarita
 */
package com.gestorempresarial.service;

import com.gestorempresarial.dto.LoginRequestDTO;
import com.gestorempresarial.dto.RegisterRequestDTO;
import com.gestorempresarial.model.Usuario;
import com.gestorempresarial.repository.UsuarioRepository;
import com.gestorempresarial.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final UsuarioRepository usuarioRepository;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    /**
     * Registra un nuevo usuario en el sistema
     * @param registerRequest Datos del usuario a registrar
     * @return Usuario registrado
     * @throws RuntimeException si el username o email ya existen
     */
    @Transactional
    public Usuario registrarUsuario(RegisterRequestDTO registerRequest) {
        // Validar si el username ya existe
        if (usuarioRepository.existsByUsername(registerRequest.getUsername())) {
            throw new RuntimeException("El nombre de usuario '" + registerRequest.getUsername() + "' ya está registrado");
        }
        
        // Validar si el email ya existe
        if (usuarioRepository.existsByEmail(registerRequest.getEmail())) {
            throw new RuntimeException("El email '" + registerRequest.getEmail() + "' ya está registrado");
        }
        
        // Crear nuevo usuario
        Usuario usuario = new Usuario();
        usuario.setUsername(registerRequest.getUsername());
        usuario.setEmail(registerRequest.getEmail());
        usuario.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        usuario.setRol("USER");
        usuario.setActivo(true);
        usuario.setFechaRegistro(LocalDateTime.now());
        
        return usuarioRepository.save(usuario);
    }
    
    /**
     * Autentica a un usuario con username y password
     * @param loginRequest Credenciales de login
     * @return Token JWT y datos del usuario
     * @throws RuntimeException si las credenciales son incorrectas
     */
    public String autenticarUsuario(LoginRequestDTO loginRequest) {
        // Buscar usuario por username
        Optional<Usuario> usuarioOpt = usuarioRepository.findByUsername(loginRequest.getUsername());
        
        if (usuarioOpt.isEmpty()) {
            throw new RuntimeException("Credenciales inválidas. Usuario no encontrado");
        }
        
        Usuario usuario = usuarioOpt.get();
        
        // Verificar si el usuario está activo
        if (!usuario.isActivo()) {
            throw new RuntimeException("Usuario inactivo. Contacte al administrador");
        }
        
        // Verificar contraseña
        if (!passwordEncoder.matches(loginRequest.getPassword(), usuario.getPassword())) {
            throw new RuntimeException("Credenciales inválidas. Contraseña incorrecta");
        }
        
        // Actualizar último acceso
        usuario.setUltimoAcceso(LocalDateTime.now());
        usuarioRepository.save(usuario);
        
        // Generar token JWT
        return jwtUtil.generateToken(usuario.getUsername());
    }
    
    /**
     * Autentica a un usuario con username y password (versión simple sin JWT)
     * @param username Nombre de usuario
     * @param password Contraseña
     * @return true si las credenciales son correctas, false en caso contrario
     */
    public boolean autenticarSimple(String username, String password) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByUsername(username);
        if (usuarioOpt.isEmpty()) {
            return false;
        }
        Usuario usuario = usuarioOpt.get();
        return passwordEncoder.matches(password, usuario.getPassword()) && usuario.isActivo();
    }
    
    /**
     * Obtiene un usuario por su username
     * @param username Nombre de usuario
     * @return Optional con el usuario encontrado
     */
    public Optional<Usuario> obtenerUsuarioPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }
    
    /**
     * Obtiene un usuario por su email
     * @param email Correo electrónico
     * @return Optional con el usuario encontrado
     */
    public Optional<Usuario> obtenerUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }
}