package com.chakray.basiccrud.service;

import java.util.List;

import com.chakray.basiccrud.dto.request.UsuarioCreateRequest;
import com.chakray.basiccrud.dto.request.UsuarioUpdateRequest;
import com.chakray.basiccrud.model.Usuario;

/**
 * Interfaz que define las operaciones de negocio para la gestión de usuarios.
 * 
 * <p>
 * Esta interfaz establece el contrato para la capa de servicio, proporcionando
 * los métodos necesarios para realizar operaciones CRUD (Crear, Leer,
 * Actualizar, Eliminar) sobre la entidad {@link Usuario}.
 * </p>
 * 
 * @author harold.cruz@chakray.com
 */
public interface UsuarioService {
	/**
	 * Obtiene una lista con todos los usuarios registrados en el sistema.
	 * 
	 * <p>
	 * Este método recupera todos los usuarios almacenados en la base de datos, sin
	 * aplicar ningún filtro o paginación.
	 * </p>
	 * 
	 * @return Lista de objetos {@link Usuario} con todos los usuarios del sistema.
	 *         Si no existen usuarios, retorna una lista vacía.
	 */
	List<Usuario> obtenerUsuarios();

	/**
	 * Obtiene un usuario específico por su identificador único.
	 * 
	 * <p>
	 * Este método busca y retorna el usuario cuyo ID coincida con el proporcionado.
	 * </p>
	 * 
	 * @param id Identificador único del usuario a buscar.
	 * @return El objeto {@link Usuario} encontrado.
	 */
	Usuario obtenerUsuarioPorId(Long id);

	/**
	 * Crea un nuevo usuario en el sistema.
	 * 
	 * <p>
	 * Este método recibe los datos del usuario a través del DTO
	 * {@link UsuarioCreateRequest}, realiza las validaciones necesarias y persiste
	 * la información en la base de datos.
	 * </p>
	 * 
	 * @param usuarioCreateRequest DTO con los datos del usuario a crear.
	 * @return El objeto {@link Usuario} creado con su ID generado automáticamente.
	 */
	Usuario crearUsuario(UsuarioCreateRequest usuarioCreateRequest);

	/**
	 * Elimina un usuario del sistema por su identificador único.
	 * 
	 * <p>
	 * Este método elimina permanentemente el usuario de la base de datos.
	 * </p>
	 * 
	 * <p>
	 * La operación es irreversible. Una vez eliminado, el usuario no podrá ser
	 * recuperado.
	 * </p>
	 * 
	 * @param id Identificador único del usuario a eliminar.
	 * 
	 */
	void eliminarUsuarioPorId(Long id);

	/**
	 * Actualiza los datos de un usuario existente.
	 * 
	 * <p>
	 * Este método reemplaza completamente los datos del usuario identificado por el
	 * ID con la información proporcionada en el DTO. No se realiza un merge
	 * parcial, todos los campos del DTO deben ser proporcionados.
	 * </p>
	 * 
	 * @param usuarioUpdateRequest DTO con los nuevos datos del usuario.
	 * @param id                   Identificador único del usuario a actualizar.
	 * @return El objeto {@link Usuario} actualizado con los nuevos datos.
	 */
	Usuario actualizarUsuario(UsuarioUpdateRequest usuarioUpdateRequest, Long id);

}