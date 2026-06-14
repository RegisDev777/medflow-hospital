package br.com.regis.medflow.services;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.regis.medflow.dtos.PacienteRequestDTO;
import br.com.regis.medflow.dtos.PacienteResponseDTO;
import br.com.regis.medflow.entities.Paciente;
import br.com.regis.medflow.enums.StatusPaciente;
import br.com.regis.medflow.exceptions.BusinessException;
import br.com.regis.medflow.exceptions.ResourceNotFoundException;
import br.com.regis.medflow.repositories.PacienteRepository;

@Service
public class PacienteService {
   
	
	
	  private final PacienteRepository pacienteRepository;
	  
	  
	  public PacienteService(PacienteRepository pacienteRepository) {
	       this.pacienteRepository = pacienteRepository;
	  }
	  
	  
	  
	  //metodo cadastra paciente
	  public PacienteResponseDTO cadastraPaciente(PacienteRequestDTO request) {
		   
		  Paciente paciente = new Paciente();
		  paciente.setNome(request.getNome());
		  paciente.setDataNascimento(request.getDataNascimento());
		  paciente.setSexo(request.getSexo());
		  paciente.setTelefone(request.getTelefone());
		  paciente.setIdentidade(request.getIdentidade());
		  
		  Paciente pacienteSalvo = pacienteRepository.save(paciente);
		  return new PacienteResponseDTO(pacienteSalvo);		  
	  }
	  
	  
	  
	  //metodo listar todos
	  public List<PacienteResponseDTO> listarTodos() {
		  return  pacienteRepository.findAll()
				  .stream()
				  .map(PacienteResponseDTO::new)
				  .toList();
	  }
	  
	  
	  
	  //metodo  listar por status
	  public List<PacienteResponseDTO> listarPorStatus(StatusPaciente status){
		  return pacienteRepository.findByStatus(status)
				  .stream()
				  .map(PacienteResponseDTO::new)
				  .toList();
	  }
	  
	  
	  //metodo  atualizar paciente
	  public PacienteResponseDTO atualizarPaciente(Long id, PacienteRequestDTO request) {
	        Paciente paciente = buscarPacientePorId(id);

	        if (paciente.getStatus() == StatusPaciente.INATIVO) {
	            throw new BusinessException("Não é possível atualizar um paciente inativo.");
	        }

	        validarIdentidadeDuplicadaNaAtualizacao(request.getIdentidade(), id);

	        paciente.setNome(request.getNome());
	        paciente.setDataNascimento(request.getDataNascimento());
	        paciente.setSexo(request.getSexo());
	        paciente.setTelefone(request.getTelefone());
	        paciente.setIdentidade(request.getIdentidade());

	        Paciente pacienteAtualizado = pacienteRepository.save(paciente);

	        return new PacienteResponseDTO(pacienteAtualizado);
	    }

	  
	  
	     // metodo inativar paciente
	    public void inativarPaciente(Long id) {
	        Paciente paciente = buscarPacientePorId(id);

	        if (paciente.getStatus() == StatusPaciente.INTERNADO) {
	            throw new BusinessException("Não é possível inativar um paciente internado.");
	        }

	        paciente.setStatus(StatusPaciente.INATIVO);

	        pacienteRepository.save(paciente);
	    }

	    
	    
	    
	    //metodo buscar paciente
	    private Paciente buscarPacientePorId(Long id) {
	        return pacienteRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Paciente não encontrado com ID: " + id));
	    }

	    
	    
	    //metodo de validacao
	    private void validarIdentidadeDuplicada(String identidade) {
	        if (pacienteRepository.existsByIdentidade(identidade)) {
	            throw new BusinessException("Já existe um paciente cadastrado com essa identidade.");
	        }
	    }
	    private void validarIdentidadeDuplicadaNaAtualizacao(String identidade, Long id) {
	        if (pacienteRepository.existsByIdentidadeAndIdNot(identidade, id)) {
	            throw new BusinessException("Já existe outro paciente cadastrado com essa identidade.");
	        }
	    }
	  
	
	
}
