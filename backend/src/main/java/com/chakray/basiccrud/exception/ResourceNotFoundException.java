package com.chakray.basiccrud.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;

/**
 * Excepción lanzada cuando un recurso solicitado no existe en la base de datos.
 * 
 * <p>
 * Produce una respuesta {@code 404 NOT FOUND} con el tipo y el identificador
 * del recurso ausente incluidos en el mensaje.
 * </p>
 */
@Getter
public class ResourceNotFoundException extends BusinessException {
	private static final long serialVersionUID = -7151529073793108775L;
	private final String resourceType;
	private final Long resourceId;

	/**
	 * @param resourceType	nombre de la entidad buscada
	 * @param resourceId	identificador con el que se realizó la busqueda
	 */
	public ResourceNotFoundException(String resourceType, Long resourceId) {
		super(String.format("%s no encontrado con id: %s", resourceType, resourceId), HttpStatus.NOT_FOUND,
				"RESOURCE_NOT_FOUND");
		this.resourceType = resourceType;
		this.resourceId = resourceId;
	}
}
