package com.chakray.basiccrud.exception;

import java.net.http.HttpResponse;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.chakray.basiccrud.dto.response.ErrorResponse;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

/**
 * Manejador global de excepciones para la API
 * 
 * <p>
 * Intercepta excepciones lanzadas desde cualquier controlador y las convierte
 * en respuestas {@link ErrorResponse} con formato consistente. Cada respuesta
 * incluye un {@code traceId} para correlación en logs, tomado del MDC si existe
 * o generado automáticamente en caso contrario.
 * </p>
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
	private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	@SuppressWarnings("javadoc")
	@ExceptionHandler(BusinessException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException ex, WebRequest request) {
		String traceId = getOrCreateTraceId();

		log.warn("Business Exception [{}]: {}-{}", traceId, ex.getErrorCode(), ex.getStatus().value());

		ErrorResponse error = ErrorResponse.builder().timestamp(Instant.now()).status(ex.getStatus().value())
				.error(ex.getErrorCode()).message(ex.getMessage()).path(extractPath(request)).traceId(traceId).build();

		return new ResponseEntity<>(error, ex.getStatus());
	}

	@SuppressWarnings("javadoc")
	@ExceptionHandler(ResourceNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex,
			WebRequest request) {
		String traceId = getOrCreateTraceId();

		log.warn("Recurso no encontrado [{}]: {} con el id {}", traceId, ex.getResourceType(), ex.getResourceId());

		ErrorResponse error = ErrorResponse.builder().timestamp(Instant.now()).status(ex.getStatus().value())
				.error(ex.getErrorCode()).message(ex.getMessage()).path(extractPath(request)).traceId(traceId).build();

		return new ResponseEntity<>(error, ex.getStatus());
	}

	@SuppressWarnings("javadoc")
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
			WebRequest request) {

		String traceId = getOrCreateTraceId();

		Map<String, List<String>> validationErrors = new HashMap<>();

		for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
			validationErrors.computeIfAbsent(fieldError.getField(), k -> new ArrayList<>())
					.add(fieldError.getDefaultMessage());
		}

		log.info("Request validation failed [{}]: {}", traceId, validationErrors);

		ErrorResponse error = ErrorResponse.builder().timestamp(Instant.now()).status(HttpStatus.BAD_REQUEST.value())
				.error("VALIDATION_ERROR").message("Falló la validación del Request").path(extractPath(request))
				.traceId(traceId).validationErrors(validationErrors).build();

		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ErrorResponse> handleConstraintViolation(ConstraintViolationException ex,
			WebRequest request) {

		String traceId = getOrCreateTraceId();

		Map<String, List<String>> validationErrors = new HashMap<>();

		for (ConstraintViolation<?> violation : ex.getConstraintViolations()) {
			String field = violation.getPropertyPath().toString();
			validationErrors.computeIfAbsent(field, k -> new ArrayList<>()).add(violation.getMessage());
		}

		log.info("Constraint violation [{}]: {}", traceId, validationErrors);

		ErrorResponse error = ErrorResponse.builder().timestamp(Instant.now()).status(HttpStatus.BAD_REQUEST.value())
				.error("VALIDATION_ERROR").message("Falló la validación de parametros").path(extractPath(request))
				.traceId(traceId).validationErrors(validationErrors).build();

		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}

	@SuppressWarnings("javadoc")
	@ExceptionHandler(Exception.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ResponseEntity<ErrorResponse> handleUnexpected(Exception ex, WebRequest request) {
		String traceId = getOrCreateTraceId();
		log.error("Error inesperado [{}]", traceId, ex);

		ErrorResponse error = ErrorResponse.builder().timestamp(Instant.now())
				.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).error("INTERNAL_ERROR")
				.message("Ocurrió un error inesperado").path(extractPath(request)).traceId(traceId).build();

		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	private String getOrCreateTraceId() {
		String traceId = MDC.get("traceId");
		if (traceId == null || traceId.isEmpty()) {
			traceId = UUID.randomUUID().toString().replace("-", "").substring(0, 16);
		}
		return traceId;
	}

	private String extractPath(WebRequest request) {
		return request.getDescription(false).replace("uri=", "");
	}
}
