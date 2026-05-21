package com.chakray.basiccrud.exception;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;

import lombok.Getter;

/**
 * Excepción lanzada cuando una validación de negocio manual falla.
 * 
 * <p>
 * A diferencia de {@linkp MethodArgumentNotValidationException}, esta excepción
 * cubre reglas que Bean Validation no puede expresar declarativamente
 * </p>
 */
@Getter
public class ValidationException extends BusinessException {
	private static final long serialVersionUID = 8133369364087385754L;
	private final Map<String, List<String>> errors;

	/**
	 * @param errors mapa de campo -> lista de mensajes de error correspondientes
	 */
	public ValidationException(Map<String, List<String>> errors) {
		super("Falló validación", HttpStatus.BAD_REQUEST, "VALIDATION_ERROR");
		this.errors = errors;
	}

}
