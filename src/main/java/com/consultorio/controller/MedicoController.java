package com.consultorio.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import com.consultorio.entity.Medico;
import com.consultorio.service.MedicoService;


@RestController
@RequestMapping("api/medico")
public class MedicoController {
	
	@Autowired
	private MedicoService medicoService;
	
	   @PostMapping
	    public ResponseEntity<Map<String, Object>> guardar(@Valid @RequestBody Medico request, BindingResult bindingResult) {
	        Map<String, Object> response = new HashMap<>();

	        if (bindingResult.hasErrors()) {
	            String errorMsg = bindingResult.getFieldError().getDefaultMessage();
	            response.put("mensaje", "Error en la creación del Médico.");
	            response.put("error", errorMsg);
	            response.put("status", HttpStatus.BAD_REQUEST.value());
	            return ResponseEntity.badRequest().body(response);
	        }

	        try {
	            Medico creado = medicoService.guardar(request);
	            response.put("medico", creado);
	            response.put("mensaje", "Médico creado correctamente.");
	            response.put("status", HttpStatus.OK.value());
	            return ResponseEntity.ok(response);
	        } catch (Exception e) {
	            response.put("mensaje", "Error en la creación del Médico.");
	            response.put("error", e.getMessage());
	            response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	        }
	    }

	    // Listar médicos
	    @GetMapping
	    public ResponseEntity<Map<String, Object>> listar() {
	        Map<String, Object> response = new HashMap<>();
	        List<Medico> medicos = medicoService.listar();
	        
	        try {
	        	
	        	if(medicos.isEmpty()) {
	        	   response.put("mensage", "No hay medicos creados." );
	        	}else {
	        	   response.put("medicos", medicos );   
		           response.put("mensage", "Lista de medicos." );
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

	    // Obtener médico por ID
	    @GetMapping("/{id}")
	    public ResponseEntity<Map<String, Object>> get(@PathVariable Integer id) {
	        Map<String, Object> response = new HashMap<>();

	        try {
	            Medico medico = medicoService.get(id);
	            response.put("medico", medico);
	            response.put("mensaje", "Médico encontrado.");
	            response.put("status", HttpStatus.OK.value());
	            return ResponseEntity.ok(response);
	        } catch (Exception e) {
	            response.put("mensaje", "Error al buscar el médico.");
	            response.put("error", e.getMessage());
	            response.put("status", HttpStatus.NOT_FOUND.value());
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	        }
	    }

	    // Actualizar médico
	    @PutMapping("/{id}")
	    public ResponseEntity<Map<String, Object>> actualizar(@PathVariable Integer id, @Valid @RequestBody Medico request, BindingResult bindingResult) {
	        Map<String, Object> response = new HashMap<>();

	        if (bindingResult.hasErrors()) {
	            String errorMsg = bindingResult.getFieldError().getDefaultMessage();
	            response.put("mensaje", "Error en la actualización del Médico.");
	            response.put("error", errorMsg);
	            response.put("status", HttpStatus.BAD_REQUEST.value());
	            return ResponseEntity.badRequest().body(response);
	        }

	        try {
	            Medico actualizado = medicoService.actualizar(id, request);
	            response.put("medico", actualizado);
	            response.put("mensaje", "Médico actualizado correctamente.");
	            response.put("status", HttpStatus.OK.value());
	            return ResponseEntity.ok(response);
	        } catch (Exception e) {
	            response.put("mensaje", "Error en la actualización del Médico.");
	            response.put("error", e.getMessage());
	            response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	        }
	    }
	
	 @DeleteMapping("/{id}")
	public ResponseEntity<String> eliminar(@PathVariable Integer id) {
	    
    	boolean eliminado = medicoService.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok("Medico eliminado correctamente");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Medico no encontrado");
        }
       
    }
	

}
