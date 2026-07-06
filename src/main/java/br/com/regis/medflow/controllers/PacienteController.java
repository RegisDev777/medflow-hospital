package br.com.regis.medflow.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.regis.medflow.dtos.PacienteRequestDTO;
import br.com.regis.medflow.dtos.PacienteResponseDTO;
import br.com.regis.medflow.services.PacienteService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

	
	private final PacienteService pacienteService;
	
	
	       public PacienteController(PacienteService pacienteService) {
	    	   this.pacienteService = pacienteService;
	       }
	
	       
	       
	       //cadastra
	       public ResponseEntity<PacienteResponseDTO> cadastraPaciente(@RequestBody @Valid PacienteRequestDTO request){
	    	   PacienteResponseDTO paciente = pacienteService.cadastraPaciente(request);
	    	   return ResponseEntity.status(HttpStatus.CREATED).body(paciente); 
	       }
	       
	       //listar Pacientes
	       public ResponseEntity<List<PacienteResponseDTO>> listar(){
	    	   List<PacienteResponseDTO>  listPacientes = pacienteService.listarTodos();
	    	   return ResponseEntity.ok(listPacientes);
	       }
	      
}
