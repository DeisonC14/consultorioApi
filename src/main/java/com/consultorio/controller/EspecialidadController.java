package com.consultorio.controller;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.consultorio.entity.Especialidad;
import com.consultorio.service.EspecialidadService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/especialidad")
public class EspecialidadController {
	
	@Autowired
	private EspecialidadService especialidadService;
	
	@PostMapping
	public ResponseEntity<Map<String, Object>> guardar(@Valid @RequestBody Especialidad request, BindingResult bindingResult ) {
		Map<String, Object> response = new HashMap<>();
		
		if (bindingResult.hasErrors()) {
            String errorMsg = bindingResult.getFieldError().getDefaultMessage();
            response.put("mensaje", "Error en la creación del paciente.");
            response.put("error", errorMsg);
            response.put("status", HttpStatus.BAD_REQUEST.value());

            return ResponseEntity.badRequest().body(response);
        }
		

		try {
       	        	            
			Especialidad creado = especialidadService.guardar(request);
             
            response.put("especialidad", creado);
            response.put("mensaje", "Especialidad creado correctamente.");
            response.put("status", HttpStatus.OK.value());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
           
            response.put("mensaje", "Error en la creación de la Especialidad.");
            response.put("error", e.getMessage());
            response.put("status", HttpStatus.NOT_FOUND.value());
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
	}
	
	@GetMapping
	public ResponseEntity<Map<String, Object>>  listar() {
    	Map<String, Object> response = new HashMap<>();
    		
        
        try {
        	List<Especialidad> esp = especialidadService.listar();
        	
	        if (!esp.isEmpty()) {
	        	response.put("especialidad", esp );   
	        	response.put("mensage", "Lista de especialidades." );
	        }else {
	        	response.put("mensage", "No hay especialidad creados." );
	        }
	        
	        response.put("status", HttpStatus.OK.value());
	        return ResponseEntity.ok(response);
        } catch (Exception e) {
        	response.put("mensaje", "Error en la busqueda de la especialidad.");
        	response.put("error",  e.getMessage());
        	response.put("status", HttpStatus.NOT_FOUND.value());
 		   
        	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }    
    }
	
	@GetMapping("/{id}")
	 public ResponseEntity<Map<String, Object>>  get(@PathVariable Integer id) {
    	Map<String, Object> response = new HashMap<>();
    	    	
    	try {	
    		Especialidad esp = especialidadService.get(id);
            if(esp != null) {
            	response.put("especialidad", esp);
            	
            }else {
            	response.put("mensaje", "especialidad no encontradoa."+id);
            }
            
            response.put("status", HttpStatus.OK.value());        
		    return ResponseEntity.ok(response);
        
        } catch (Exception e) {
		    response.put("mensaje", "Error en la busqueda de la especialidad.");
		    response.put("error",  e.getMessage());
		    response.put("status", HttpStatus.NOT_FOUND.value());
		   
		    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
       }
    }
	
	@PutMapping("/{id}")
	public ResponseEntity<Map<String, Object>> actualizar(@PathVariable Integer id,@Valid  @RequestBody Especialidad request, BindingResult bindingResult) {
        Map<String, Object> response= new HashMap<>();
        
        if (bindingResult.hasErrors()) {
            String errorMsg = bindingResult.getFieldError().getDefaultMessage();
            response.put("mensaje", "Error en la creación de la especialidad.");
            response.put("error", errorMsg);
            response.put("status", HttpStatus.BAD_REQUEST.value());

            return ResponseEntity.badRequest().body(response);
        }
        
        Especialidad especialidad = especialidadService.actualizar(id, request);
        try {
        	if(especialidad!=null) {
        		response.put("especialidad", especialidad);
        		response.put("mensaje", "especialidad actualizado");
        	}else {
        		response.put("error", "especialidad no encontrado. ");
        	}
        	
        	response.put("status", HttpStatus.OK.value());        
		    return ResponseEntity.ok(response);
		} catch (Exception e) {
			response.put("mensaje", "Error en la busqueda del especialidad.");
		    response.put("error",  e.getMessage());
		    response.put("status", HttpStatus.NOT_FOUND.value());
		   
		    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
		}
    }
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> eliminar(@PathVariable Integer id) {
	    
    	boolean eliminado =  especialidadService.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok("especialidad eliminadoa correctamente");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("especialidad no encontrada");
        }
       
    }
	

}
