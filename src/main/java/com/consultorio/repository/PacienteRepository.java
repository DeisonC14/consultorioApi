package com.consultorio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.consultorio.entity.Paciente;

public interface PacienteRepository  extends JpaRepository<Paciente, Integer> {

}
