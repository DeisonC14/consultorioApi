package com.consultorio.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;


@Entity
@Table(name="citas")
@Data
public class Citas {
	
	@Id
	@Column
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime fechaasignacion;
	
	@NotNull(message = "La fecha es obligatoria")
	@FutureOrPresent(message = "La fecha no puede estar en el pasado")
	private LocalDate fecha;
    
	@NotNull(message = "La hora es obligatoria")
	private LocalTime hora;
	
	private Integer estado;
	
	@NotNull(message = "El paciente es obligatorio")
    @ManyToOne
    @JoinColumn(name = "paciente", referencedColumnName = "id")
    private Paciente paciente;
	
	@NotNull(message = "El medico es obligatorio")
    @ManyToOne
    @JoinColumn(name = "medico", referencedColumnName = "id")
    private Medico medico;
	
	

}
