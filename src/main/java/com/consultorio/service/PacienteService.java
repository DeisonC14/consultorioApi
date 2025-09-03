package com.consultorio.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.consultorio.entity.Paciente;
import com.consultorio.repository.PacienteRepository;




@Service
public class PacienteService {
	
	@Autowired
	private PacienteRepository pacienteRepository;
	
    public Paciente guardar(Paciente request) {
		
    	Paciente nuevo = new Paciente();
    	nuevo.setDireccion(request.getDireccion());
		nuevo.setNombre(request.getNombre());
		nuevo.setCorreo(request.getCorreo());
		nuevo.setTelefono(request.getTelefono());
		
		return pacienteRepository.save(nuevo);
		
	}
    
    public List<Paciente> listar(){
		return pacienteRepository.findAll();
	}
	
	public Paciente get(Integer id) {
		return pacienteRepository.findById(id).orElse(null);
	}
	
	public Paciente actualizar(Integer id,Paciente request) {
		Optional<Paciente> f= pacienteRepository.findById(id);
		
		if( f.isPresent() ) {
			Paciente nuevo = f.get();
			nuevo.setDireccion(request.getDireccion());
			nuevo.setNombre(request.getNombre());
			nuevo.setCorreo(request.getCorreo());
			nuevo.setTelefono(request.getTelefono());
			return pacienteRepository.save(nuevo);
		}else {
			return null;
		}
	}
	
	public boolean eliminar(Integer id) {
        if (pacienteRepository.existsById(id)) {
        	pacienteRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
