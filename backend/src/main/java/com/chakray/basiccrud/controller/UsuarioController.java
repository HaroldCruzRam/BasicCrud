package com.chakray.basiccrud.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chakray.basiccrud.dto.request.UsuarioCreateRequest;
import com.chakray.basiccrud.dto.request.UsuarioUpdateRequest;
import com.chakray.basiccrud.dto.response.ErrorResponse;
import com.chakray.basiccrud.model.Usuario;
import com.chakray.basiccrud.service.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de usuarios del sistema.
 * 
 * <p>
 * Este controlador expone los endpoints necesarios para realizar operaciones
 * CRUD (Crear, Leer, Actualizar, Eliminar) sobre los usuarios.
 * </p>
 * 
 * <p>
 * Todos los endpoints retornan respuestas JSON y siguen las convenciones REST.
 * </p>
 * 
 * @author harold.cruz@chakray.com
 */
@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "Gestión de usuarios")
public class UsuarioController {
	private final UsuarioService usuarioService;

	/**
	 * Obtiene una lista con todos los usuarios registrados en el sistema.
	 * 
	 * <p>
	 * Este endpoint no requiere parámetros y retorna todos los usuarios almacenados
	 * en la base de datos.
	 * </p>
	 * 
	 * @return ResponseEntity que contiene una ista de usuarios encontrados
	 */
	@Operation(summary = "Obtiene todos los usuarios guardados")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Usuarios encontrados", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = Usuario.class)) }),
			@ApiResponse(responseCode = "500", description = "Error interno del servidor", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }) })
	@GetMapping
	public ResponseEntity<List<Usuario>> obtenerUsuarios() {
		return ResponseEntity.ok(usuarioService.obtenerUsuarios());
	}

	/**
	 * Obtiene un usuario específico por su identificador único.
	 * 
	 * <p>
	 * Busca y retorna el usuario cuyo ID coincida con el proporcionado en la URL.
	 * </p>
	 * 
	 * @param id Identificador único del usuario a buscar (debe ser positivo)
	 * @return ResponseEntity que contiene el usuario encontrado
	 */
	@Operation(summary = "Obtiene un usuario dado su ID")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Usuario encontrado", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = Usuario.class)) }),
			@ApiResponse(responseCode = "404", description = "Usuario no encontrado", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }),
			@ApiResponse(responseCode = "500", description = "Error interno del servidor", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }) })
	@GetMapping("/{id}")
	public ResponseEntity<Usuario> obtenerUsuarioPorID(@PathVariable Long id) {
		return ResponseEntity.ok(usuarioService.obtenerUsuarioPorId(id));
	}

	/**
	 * Crea y guarda un nuevo usuario en el sistema.
	 * 
	 * <p>
	 * Recibe los datos del usuario a través del cuerpo de la petición, valida que
	 * cumplan con las reglas de negocio y los persiste en la base de datos.
	 * </p>
	 * 
	 * @param usuarioCreateRequest DTO con los datos del usuario a crear
	 * @return ResponseEntity que contiene usuario creado exitosamente
	 */

	@Operation(summary = "Guarda un nuevo usuario")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "Usuario guardado", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = Usuario.class)) }),
			@ApiResponse(responseCode = "400", description = "Datos no válidos", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }),
			@ApiResponse(responseCode = "500", description = "Error interno del servidor", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }) })
	@PostMapping
	public ResponseEntity<Usuario> guardarUsuario(@Valid @RequestBody UsuarioCreateRequest usuarioCreateRequest) {
		return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.crearUsuario(usuarioCreateRequest));
	}

	/**
	 * Elimina un usuario del sistema por su identificador único.
	 * 
	 * <p>
	 * Esta operación es irreversible. Una vez eliminado, el usuario no podrá ser
	 * recuperado.
	 * </p>
	 * 
	 * @param id Identificador único del usuario a eliminar (debe ser positivo)
	 * @return ResponseEntity que contiene el código HTTP 204
	 */
	@Operation(summary = "Elimina un usuario por su ID")
	@ApiResponses(value = { @ApiResponse(responseCode = "204", description = "Usuario eliminado", content = @Content),
			@ApiResponse(responseCode = "404", description = "Usuario no encontrado", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }),
			@ApiResponse(responseCode = "500", description = "Error interno del servidor", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }) })
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarUsuarioPorId(@PathVariable Long id) {
		usuarioService.eliminarUsuarioPorId(id);
		return ResponseEntity.noContent().build();
	}

	/**
	 * Actualiza parcialmente los datos de un usuario existente.
	 * 
	 * <p>
	 * Este endpoint utiliza el método PATCH para actualizar solo los campos
	 * proporcionados en la petición. No es necesario enviar todos los campos del
	 * usuario.
	 * </p>
	 * 
	 * @param usuarioUpdateRequest DTO con los datos del usuario a actualizar (puede
	 *                             contener solo algunos campos)
	 * @param id                   Identificador único del usuario a actualizar
	 *                             (debe ser positivo)
	 * @return ResponseEntity que contiene el usuario actualizado exitosamente
	 */
	@Operation(summary = "Actualiza la información de un usuario")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Usuario actualizado", content = {
			@Content(mediaType = "application/json", schema = @Schema(implementation = Usuario.class)) }) })
	@PatchMapping("/{id}")
	public ResponseEntity<Usuario> actualizarUsuario(@Valid @RequestBody UsuarioUpdateRequest usuarioUpdateRequest,
			@PathVariable Long id) {
		return ResponseEntity.ok(usuarioService.actualizarUsuario(usuarioUpdateRequest, id));
	}

}