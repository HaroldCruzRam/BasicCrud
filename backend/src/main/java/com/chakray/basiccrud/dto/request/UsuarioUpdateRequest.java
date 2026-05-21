package com.chakray.basiccrud.dto.request;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la solicitud de actualización de usuario.
 * 
 * @author harold.cruz@chakray.com
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "DTO para actualizar la información de un usuario", title = "UsuarioUpdateRequest", example = """
		{
		"nombre": "Ana María Rodríguez López",
		"edad": 32,
		"puesto": "Arquitecto de Software Senior",
		"fechaNacimiento": "15/03/1994"
		}
		""")
public class UsuarioUpdateRequest {

	@Schema(description = "Nombre completo del usuario", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(min = 2, max = 200, message = "El nombre debe tener entre 2 y 200 caracteres")
	private String nombre;

	@Schema(description = "Edad del usuario en años", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@PositiveOrZero(message = "La edad no puede ser negativa")
	private Integer edad;

	@Schema(description = "Puesto o cargo del usuario", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(min = 2, max = 200, message = "El puesto debe tener entre 2 y 200 caracteres")
	private String puesto;

	@Schema(description = "Fecha de nacimiento del usuario", pattern = "dd/MM/yyyy", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Past(message = "La fecha de nacimiento debe ser anterior a la fecha actual")
	@JsonFormat(pattern = "dd/MM/yyyy")
	private LocalDate fechaNacimiento;
}