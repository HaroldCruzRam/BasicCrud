package com.chakray.basiccrud.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;

/**
 * Excepción base para errores de negocio de la aplicación
 * 
 * <p>
 * Encapsula un {@link HttpStatus} y un código de error legible, permitiendo que
 * {@code GlobalExceptionHandler} construya respuestas HTTP consistentes.
 * </p>
 */
@Getter
public class BusinessException extends RuntimeException {
	private static final long serialVersionUID = 5979424053973324832L;

	private final HttpStatus status;
	private final String errorCode;

	/**
	 * Crea una excepción de negocio
	 * 
	 * @param message   descripción del error
	 * @param status    código HTTP asociado
	 * @param errorCode identificador del tipo de error
	 */
	public BusinessException(String message, HttpStatus status, String errorCode) {
		super(message);
		this.status = status;
		this.errorCode = errorCode;
	}
}
