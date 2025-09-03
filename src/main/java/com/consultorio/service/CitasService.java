package com.consultorio.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.consultorio.entity.Citas;
import com.consultorio.entity.Medico;
import com.consultorio.entity.Paciente;
import com.consultorio.repository.CitasRepository;
import com.consultorio.repository.MedicoRepository;
import com.consultorio.repository.PacienteRepository;


@Service
public class CitasService {
	
	@Autowired
	private PacienteRepository pacienteRepository;
	
	@Autowired
	private  MedicoRepository  medicoRepository;
	
	@Autowired
	private CitasRepository citasRepository;
	
	
	public Citas guardar(Citas request) {
		 	
	    Paciente paciente = pacienteRepository.findById(request.getPaciente().getId())
		        .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

		Medico medico = medicoRepository.findById(request.getMedico().getId())
		        .orElseThrow(() -> new RuntimeException("Médico no encontrado"));
		
		request.setPaciente(paciente);
		request.setMedico(medico);
		request.setFechaasignacion(LocalDateTime.now());
			
		return citasRepository.save(request);
    }
	
		
	public List<Citas> listar() {
        return citasRepository.findAll();
    }
	
	public Citas get(Integer id) {
        return citasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con ID: " + id));
    }
	

    // Actualizar
	 public Citas actualizar(Integer id, Citas request) {
        Citas cita = citasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con ID: " + id));    

        Paciente paciente = pacienteRepository.findById(request.getPaciente().getId())
		        .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

		Medico medico = medicoRepository.findById(request.getMedico().getId())
		        .orElseThrow(() -> new RuntimeException("Médico no encontrado"));
		
		request.setPaciente(paciente);
		request.setMedico(medico);
		request.setFechaasignacion(LocalDateTime.now());
			
		return citasRepository.save(request);
	}

      // Eliminar
	 public boolean eliminar(Integer id) {
        if (citasRepository.existsById(id)) {
        	citasRepository.deleteById(id);
            return true;
        }
        return false;
	 }


}
