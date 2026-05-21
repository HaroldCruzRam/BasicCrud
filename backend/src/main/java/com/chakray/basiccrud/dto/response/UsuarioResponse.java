package com.chakray.basiccrud.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO que representa una respuesta con la información de un usuario
 */
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioResponse {

	private Long id;
	private String nombre;
	private Integer edad;
	private String puesto;
	private LocalDate fechaNacimiento;
	private LocalDateTime fechaAlta;

}