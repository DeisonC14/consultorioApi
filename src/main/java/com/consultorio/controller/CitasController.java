package com.consultorio.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.consultorio.entity.Citas;
import com.consultorio.service.CitasService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/citas")
public class CitasController {

	@Autowired
	private CitasService citasService;
	
	   @PostMapping
	    public ResponseEntity<Map<String, Object>> guardar(@Valid @RequestBody Citas request, BindingResult bindingResult) {
	        Map<String, Object> response = new HashMap<>();

	        if (bindingResult.hasErrors()) {
	            String errorMsg = bindingResult.getFieldError().getDefaultMessage();
	            response.put("mensaje", "Error en la creación de la cita.");
	            response.put("error", errorMsg);
	            response.put("status", HttpStatus.BAD_REQUEST.value());
	            return ResponseEntity.badRequest().body(response);
	        }

	        try {
	        	Citas creada = citasService.guardar(request);
	            response.put("cita", creada);
	            response.put("mensaje", "Cita creada correctamente.");
	            response.put("status", HttpStatus.OK.value());
	            return ResponseEntity.ok(response);
	        } catch (Exception e) {
	            response.put("mensaje", "Error en la creación de la cita.");
	            response.put("error", e.getMessage());
	            response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	        }
	    }

	    // Listar médicos
	    @GetMapping
	    public ResponseEntity<Map<String, Object>> listar() {
	        Map<String, Object> response = new HashMap<>();
	        List<Citas> citas = citasService.listar();
	        
	        try {
	        	
	        	if(citas.isEmpty()) {
	        	   response.put("mensage", "No hay citas creadas." );
	        	}else {
	        	   response.put("citas", citas );   
		           response.put("mensage", "Lista de citas." );
	        	}
	        	
	        	response.put("status", HttpStatus.OK.value());
		        return ResponseEntity.ok(response);
				
			} catch (Exception e) {
				response.put("mensaje", "Error en la busqueda de citas.");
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
	        	Citas cita = citasService.get(id);
	            response.put("cita", cita);
	            response.put("mensaje", "cita encontrada.");
	            response.put("status", HttpStatus.OK.value());
	            return ResponseEntity.ok(response);
	        } catch (Exception e) {
	            response.put("mensaje", "Error al buscar la citas.");
	            response.put("error", e.getMessage());
	            response.put("status", HttpStatus.NOT_FOUND.value());
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	        }
	    }

	    // Actualizar médico
	    @PutMapping("/{id}")
	    public ResponseEntity<Map<String, Object>> actualizar(@PathVariable Integer id, @Valid @RequestBody Citas request, BindingResult bindingResult) {
	        Map<String, Object> response = new HashMap<>();

	        if (bindingResult.hasErrors()) {
	            String errorMsg = bindingResult.getFieldError().getDefaultMessage();
	            response.put("mensaje", "Error en la actualización de la citas.");
	            response.put("error", errorMsg);
	            response.put("status", HttpStatus.BAD_REQUEST.value());
	            return ResponseEntity.badRequest().body(response);
	        }

	        try {
	        	Citas actualizada = citasService.actualizar(id, request);
	            response.put("cita", actualizada);
	            response.put("mensaje", "Cita actualizada correctamente.");
	            response.put("status", HttpStatus.OK.value());
	            return ResponseEntity.ok(response);
	        } catch (Exception e) {
	            response.put("mensaje", "Error en la actualización de la cita.");
	            response.put("error", e.getMessage());
	            response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	        }
	    }
	
	 @DeleteMapping("/{id}")
	public ResponseEntity<String> eliminar(@PathVariable Integer id) {
	    
    	boolean eliminado = citasService.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok("Cita eliminado correctamente");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cita no encontrada");
        }
       
    }
	
	 
}
