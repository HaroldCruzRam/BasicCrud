package com.chakray.basiccrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chakray.basiccrud.model.Usuario;

/**
 * Repositorio JPA para la entidad {@link Usuario}.
 * 
 * <p>
 * Extiende {@link JpaRepository} para proveer operaciones CRUD para la tabla
 * {@code usuarios}.
 * </p>
 * 
 * @author harold.cruz@chakray.com
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}