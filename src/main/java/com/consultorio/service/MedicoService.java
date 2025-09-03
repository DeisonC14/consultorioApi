package com.consultorio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.consultorio.entity.Especialidad;
import com.consultorio.entity.Medico;
import com.consultorio.repository.EspecialidadRepository;
import com.consultorio.repository.MedicoRepository;


@Service
public class MedicoService {
	
	@Autowired
	private  MedicoRepository  medicoRepository;
	
	@Autowired
	private EspecialidadRepository especialidadRepository;
	
	
	public Medico guardar(Medico request) {

       Especialidad especialidad = especialidadRepository.findById(request.getEspecialidad().getId())
            .orElseThrow(() -> new RuntimeException("Especialidad no encontrada con ID: " + request.getEspecialidad().getId()));

       request.setEspecialidad(especialidad);

       return medicoRepository.save(request);
    }
	
		
	public List<Medico> listar() {
        return medicoRepository.findAll();
    }
	
	public Medico get(Integer id) {
        return medicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado con ID: " + id));
    }
	

    // Actualizar
	 public Medico actualizar(Integer id, Medico request) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado con ID: " + id));    

        Especialidad especialidad = especialidadRepository.findById(request.getEspecialidad().getId())
                .orElseThrow(() -> new RuntimeException("Especialidad no encontrada con ID: " + request.getEspecialidad().getId()));
        
        medico.setNombre(request.getNombre());
        medico.setEspecialidad(especialidad);

        return medicoRepository.save(medico);
	}

      // Eliminar
	 public boolean eliminar(Integer id) {
        if (medicoRepository.existsById(id)) {
        	medicoRepository.deleteById(id);
            return true;
        }
        return false;
	 }


}
