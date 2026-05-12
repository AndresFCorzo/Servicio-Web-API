/**
 * Implementación de UserDetailsService para Spring Security
 * Carga los datos del usuario desde la base de datos
 * 
 * @author Andres Felipe Corzo Angarita
 */
package com.gestorempresarial.service;

import com.gestorempresarial.model.Usuario;
import com.gestorempresarial.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
    
    private final UsuarioRepository usuarioRepository;
    
    /**
     * Carga un usuario por su nombre de usuario para autenticación
     * 
     * @param username Nombre de usuario
     * @return UserDetails con los datos del usuario
     * @throws UsernameNotFoundException Si el usuario no existe
     */
    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Buscar usuario en la base de datos
        Usuario usuario = usuarioRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
        
        // Verificar si el usuario está activo
        if (!usuario.isActivo()) {
            throw new UsernameNotFoundException("Usuario inactivo: " + username);
        }
        
        // Crear autoridades basadas en el rol
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + usuario.getRol());
        
        // Retornar UserDetails para Spring Security
        return new User(
            usuario.getUsername(),
            usuario.getPassword(),
            Collections.singletonList(authority)
        );
    }
}