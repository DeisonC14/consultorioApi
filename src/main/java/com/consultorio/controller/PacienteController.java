package com.consultorio.controller;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.consultorio.entity.Paciente;
import com.consultorio.service.PacienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/paciente")
public class PacienteController {
	
	@Autowired
	private PacienteService pacienteService;
	
	@PostMapping
	public ResponseEntity<Map<String, Object>> guardar(@Valid @RequestBody Paciente request, BindingResult bindingResult ) {
		Map<String, Object> response = new HashMap<>();
		
		if (bindingResult.hasErrors()) {
            String errorMsg = bindingResult.getFieldError().getDefaultMessage();
            response.put("mensaje", "Error en la creación del paciente.");
            response.put("error", errorMsg);
            response.put("status", HttpStatus.BAD_REQUEST.value());
            return ResponseEntity.badRequest().body(response);
        }		

		try {   	        	            
			Paciente creado = pacienteService.guardar(request);           
            response.put("paciente", creado);
            response.put("mensaje", "Paciente creado correctamente.");
            response.put("status", HttpStatus.OK.value());            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
           
            response.put("mensaje", "Error en la creación del Paciente.");
            response.put("error", e.getMessage());
            response.put("status", HttpStatus.NOT_FOUND.value());           
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
	}
	
	@GetMapping
	public ResponseEntity<Map<String, Object>>  listar() {
    	Map<String, Object> response = new HashMap<>();
    		
        
        try {
        	List<Paciente> paciente = pacienteService.listar();
        	
	        if (!paciente.isEmpty()) {
	        	response.put("paciente", paciente );   
	        	response.put("mensage", "Lista de pacientes." );
	        }else {
	        	response.put("mensage", "No hay pacientes creados." );
	        }
	        
	        response.put("status", HttpStatus.OK.value());
	        return ResponseEntity.ok(response);
	        
        } catch (Exception e) {
        	response.put("mensaje", "Error en la busqueda de pacientes.");
        	response.put("error",  e.getMessage());
        	response.put("status", HttpStatus.NOT_FOUND.value());
 		   
        	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }    
    }
	
	@GetMapping("/{id}")
	 public ResponseEntity<Map<String, Object>>  get(@PathVariable Integer id) {
    	Map<String, Object> response = new HashMap<>();
    	    	
    	try {	
    		Paciente paciente = pacienteService.get(id);
            if(paciente != null) {
            	response.put("paciente", paciente);
            	
            }else {
            	response.put("mensaje", "Paciente no encontrado."+id);
            }
            
            response.put("status", HttpStatus.OK.value());        
		    return ResponseEntity.ok(response);
        
        } catch (Exception e) {
		    response.put("mensaje", "Error en la busqueda del funcionario.");
		    response.put("error",  e.getMessage());
		    response.put("status", HttpStatus.NOT_FOUND.value());
		   
		    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
       }
    }
	
	@PutMapping("/{id}")
	public ResponseEntity<Map<String, Object>> actualizar(@PathVariable Integer id,@Valid  @RequestBody Paciente request, BindingResult bindingResult) {
        Map<String, Object> response= new HashMap<>();
        
        if (bindingResult.hasErrors()) {
            String errorMsg = bindingResult.getFieldError().getDefaultMessage();
            response.put("mensaje", "Error en la creación del paciente.");
            response.put("error", errorMsg);
            response.put("status", HttpStatus.BAD_REQUEST.value());

            return ResponseEntity.badRequest().body(response);
        }
        
        Paciente funcionario = pacienteService.actualizar(id, request);
        try {
        	if(funcionario!=null) {
        		response.put("funcionario", funcionario);
        		response.put("mensaje", "paciente actualizado");
        	}else {
        		response.put("error", "paciente no encontrado. ");
        	}
        	
        	response.put("status", HttpStatus.OK.value());        
		    return ResponseEntity.ok(response);
		} catch (Exception e) {
			response.put("mensaje", "Error en la busqueda del paciente.");
		    response.put("error",  e.getMessage());
		    response.put("status", HttpStatus.NOT_FOUND.value());
		   
		    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
		}
    }
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> eliminar(@PathVariable Integer id) {
	    
    	boolean eliminado =  pacienteService.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok("paciente eliminado correctamente");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("paciente no encontrado");
        }
       
    }
	

}
