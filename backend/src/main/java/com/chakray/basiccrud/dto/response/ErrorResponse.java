package com.chakray.basiccrud.dto.response;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Builder;
import lombok.Getter;

/**
 * DTO que representa una respuesta de error estandarizada
 * 
 * <p>
 * Los campos nulos se omiten automáticamente en la serialización JSON. El campo
 * {@code validationErrors} solo se incluye en errores de validación.
 * {@code deatails} queda disponible para contexto adicional opcional.
 * </p>
 */
@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {
	private final Instant timestamp;
	private final int status;
	private final String error;
	private final String message;
	private final String path;
	private final String traceId;
	private final Map<String, List<String>> validationErrors;
	private final Object details;

}