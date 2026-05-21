package com.chakray.basiccrud.service.impl;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.chakray.basiccrud.dto.request.UsuarioCreateRequest;
import com.chakray.basiccrud.dto.request.UsuarioUpdateRequest;
import com.chakray.basiccrud.exception.BusinessException;
import com.chakray.basiccrud.exception.ResourceNotFoundException;
import com.chakray.basiccrud.model.Usuario;
import com.chakray.basiccrud.repository.UsuarioRepository;
import com.chakray.basiccrud.service.UsuarioService;

import lombok.RequiredArgsConstructor;

/**
 * Implementación del servicio de gestión de usuarios.
 * 
 * <p>
 * Todas las operaciones de lectura son de solo lectura por defecto. Las
 * operaciones de escritura sobreescriben la transacción explícitamente.
 * </p>
 * 
 * @author harold.cruz@chakray.com
 */
@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class UsuarioServiceImpl implements UsuarioService {

	private final UsuarioRepository usuarioRepository;
	private static final String USUARIO = "usuario";

	@Override
	public List<Usuario> obtenerUsuarios() {
		return usuarioRepository.findAll();
	}

	@Override
	public Usuario obtenerUsuarioPorId(Long id) {
		if (id == null) {
			throw new BusinessException("El ID no puede ser núlo", HttpStatus.BAD_REQUEST, "BAD_REQUEST");
		}
		return usuarioRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(USUARIO, id));
	}

	@Override
	@Transactional
	public Usuario crearUsuario(UsuarioCreateRequest usuarioCreateRequest) {
		if (usuarioCreateRequest == null || usuarioCreateRequest.getNombre() == null
				|| usuarioCreateRequest.getNombre().isBlank() || usuarioCreateRequest.getPuesto() == null
				|| usuarioCreateRequest.getPuesto().isBlank() || usuarioCreateRequest.getFechaNacimiento() == null
				|| usuarioCreateRequest.getFechaNacimiento().isAfter(LocalDate.now())) {
			throw new BusinessException("Datos no válidos", HttpStatus.BAD_REQUEST, "BAD_REQUEST");
		}

		if (Period.between(usuarioCreateRequest.getFechaNacimiento(), LocalDate.now())
				.getYears() != usuarioCreateRequest.getEdad()) {
			throw new BusinessException("La edad no coincide con la fecha de nacimiento", HttpStatus.BAD_REQUEST,
					"BAD_REQUEST");
		}

		Usuario usuario = new Usuario();
		usuario.setNombre(usuarioCreateRequest.getNombre());
		usuario.setPuesto(usuarioCreateRequest.getPuesto());
		usuario.setEdad(usuarioCreateRequest.getEdad());
		usuario.setFechaNacimiento(usuarioCreateRequest.getFechaNacimiento());

		usuario = usuarioRepository.save(usuario);
		return usuario;
	}

	@Override
	@Transactional
	public void eliminarUsuarioPorId(Long id) {
		usuarioRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(USUARIO, id));
		usuarioRepository.deleteById(id);
	}

	@Override
	@Transactional
	public Usuario actualizarUsuario(UsuarioUpdateRequest usuarioUpdateRequest, Long id) {
		if (usuarioUpdateRequest == null || id == null) {
			throw new BusinessException("Datos no válidos", HttpStatus.BAD_REQUEST, "BAD_REQUEST");
		}
		Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(USUARIO, id));
		if (usuarioUpdateRequest.getNombre() != null && !usuarioUpdateRequest.getNombre().isBlank()) {
			usuario.setNombre(usuarioUpdateRequest.getNombre());
		}
		if (usuarioUpdateRequest.getPuesto() != null && !usuarioUpdateRequest.getPuesto().isBlank()) {
			usuario.setPuesto(usuarioUpdateRequest.getPuesto());
		}
		if (usuarioUpdateRequest.getFechaNacimiento() != null
				&& !usuarioUpdateRequest.getFechaNacimiento().isAfter(LocalDate.now())) {
			usuario.setFechaNacimiento(usuarioUpdateRequest.getFechaNacimiento());
			usuario.setEdad(Period.between(usuarioUpdateRequest.getFechaNacimiento(), LocalDate.now()).getYears());
		}
		if (usuarioUpdateRequest.getEdad() != null) {
			if (Period.between(usuario.getFechaNacimiento(), LocalDate.now()).getYears() != usuarioUpdateRequest
					.getEdad()) {
				throw new BusinessException("La edad no coincide con la fecha de nacimiento", HttpStatus.BAD_REQUEST,
						"BAD_REQUEST");
			}
			usuario.setEdad(usuarioUpdateRequest.getEdad());
		}

		usuario = usuarioRepository.save(usuario);
		return usuario;
	}

}