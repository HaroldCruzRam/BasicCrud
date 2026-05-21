package com.chakray.basiccrud.dto.request;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la solicitud de creación de usuario.
 * 
 * @author harold.cruz@chakray.com
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "DTO para crear un usuario", title = "UsuarioCreateRequest", example = """
		{
		"nombre": "Ana María Rodríguez López",
		"edad": 32,
		"puesto": "Arquitecto de Software Senior",
		"fechaNacimiento": "15/03/1994"
		}
		""")
public class UsuarioCreateRequest {

	@Schema(description = "Nombre completo del usuario", minLength = 2, maxLength = 200, requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "El nombre es obligatorio")
	@Size(min = 2, max = 200, message = "El nombre debe tener entre 2 y 200 caractéres")
	private String nombre;

	@Schema(description = "Edad del usuario en años", minimum = "0", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "La edad es obligatoria")
	@PositiveOrZero(message = "La edad no puede ser negativa")
	private Integer edad;

	@Schema(description = "Puesto o cargo del usuario", minLength = 2, maxLength = 200, requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "El puesto es obligatorio")
	@Size(min = 2, max = 200, message = "El puesto debe tener entre 2 y 200 caractéres")
	private String puesto;

	@Schema(description = "Fecha de nacimiento del usuario", pattern = "dd/MM/yyyy", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "La fecha de nacimiento es obligatoria")
	@Past(message = "La fecha de nacimiento debe ser anterior a la fecha actual")
	@JsonFormat(pattern = "dd/MM/yyyy")
	private LocalDate fechaNacimiento;
}