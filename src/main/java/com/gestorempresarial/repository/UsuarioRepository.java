/**
 * Repositorio para operaciones CRUD de usuarios
 * Proporciona métodos para buscar por username y email
 * 
 * @author Thomas Felipe Colmenares Perdomo
 */
package com.gestorempresarial.repository;

import com.gestorempresarial.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    /**
     * Busca un usuario por su nombre de usuario
     * @param username Nombre de usuario
     * @return Optional con el usuario encontrado
     */
    Optional<Usuario> findByUsername(String username);
    
    /**
     * Busca un usuario por su email
     * @param email Correo electrónico
     * @return Optional con el usuario encontrado
     */
    Optional<Usuario> findByEmail(String email);
    
    /**
     * Verifica si existe un usuario con el username dado
     * @param username Nombre de usuario
     * @return true si existe, false en caso contrario
     */
    boolean existsByUsername(String username);
    
    /**
     * Verifica si existe un usuario con el email dado
     * @param email Correo electrónico
     * @return true si existe, false en caso contrario
     */
    boolean existsByEmail(String email);
    
    /**
     * Busca usuario por username y password (para autenticación básica)
     * @param username Nombre de usuario
     * @param password Contraseña
     * @return Optional con el usuario encontrado
     */
    Optional<Usuario> findByUsernameAndPassword(String username, String password);
}