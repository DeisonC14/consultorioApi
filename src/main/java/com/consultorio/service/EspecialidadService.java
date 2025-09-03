package com.consultorio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.consultorio.entity.Especialidad;
import com.consultorio.repository.EspecialidadRepository;

@Service
public class EspecialidadService {
	
	@Autowired
	private EspecialidadRepository espRepository;
	
    public Especialidad guardar(Especialidad request) {
		
    	Especialidad nuevo = new Especialidad();
		nuevo.setNombre(request.getNombre());
		
		return espRepository.save(nuevo);
		
	}
    
    public List<Especialidad> listar(){
		return espRepository.findAll();
	}
	
	public Especialidad get(Integer id) {
		return espRepository.findById(id).orElse(null);
	}
	
	public Especialidad actualizar(Integer id,Especialidad request) {
		Optional<Especialidad> f= espRepository.findById(id);
		
		if( f.isPresent() ) {
			Especialidad nuevo = f.get();
			nuevo.setNombre(request.getNombre());
			return espRepository.save(nuevo);
		}else {
			return null;
		}
	}
	
	public boolean eliminar(Integer id) {
        if (espRepository.existsById(id)) {
        	espRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
