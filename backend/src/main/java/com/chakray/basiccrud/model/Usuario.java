package com.chakray.basiccrud.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA que representa la tabla 'usuarios' en la base de datos.
 * 
 * <p>
 * Esta clase mapea la estructura de la tabla usuarios y contiene las
 * validaciones y configuraciones necesarias para la persistencia.
 * </p>
 * 
 * @author harold.cruz@chakray.com
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuarios")
@Schema(description = "Entidad que representa un usuario en el sistema", title = "Usuario", example = """
		{
		"id": 1,
		"nombre": "Ana María Rodríguez López",
		"edad": 32,
		"puesto": "Arquitecto de Software Senior",
		"fechaNacimiento": "15/03/1994",
		"fechaAlta": "15/04/2026 10:30:00"
		}
		""")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(description = "Identificador único del usuario", accessMode = Schema.AccessMode.READ_ONLY)
	private Long id;

	@NotBlank(message = "El nombre es obligatorio")
	@Size(min = 2, max = 200, message = "El nombre debe tener entre 2 y 200 caractéres")
	@Column(name = "nombre", nullable = false)
	@Schema(description = "Nombre completo del usuario", requiredMode = Schema.RequiredMode.REQUIRED)
	private String nombre;

	@PositiveOrZero(message = "La edad no puede ser negativa")
	@Column(name = "edad", nullable = false)
	@Schema(description = "Edad del usuario en años", minimum = "0", requiredMode = Schema.RequiredMode.REQUIRED)
	private Integer edad;

	@NotBlank(message = "El puesto es obligatorio")
	@Size(min = 2, max = 200, message = "El puesto debe tener entre 2 y 200 caractéres")
	@Column(name = "puesto", nullable = false)
	@Schema(description = "Puesto del usuario", example = "Desarrollador Senior", requiredMode = Schema.RequiredMode.REQUIRED)
	private String puesto;

	@Past(message = "La fecha de nacimiento debe ser anterior a la fecha actual")
	@JsonFormat(pattern = "dd/MM/yyyy")
	@Column(name = "fecha_nacimiento", nullable = false)
	@Schema(description = "Fecha de nacimiento", pattern = "dd/MM/yyyy", requiredMode = Schema.RequiredMode.REQUIRED)
	private LocalDate fechaNacimiento;

	@JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
	@Generated(event = EventType.INSERT)
	@Column(name = "fecha_alta", nullable = false, insertable = false, updatable = false)
	@Schema(description = "Fecha y hora de creación del registro", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime fechaAlta;
}