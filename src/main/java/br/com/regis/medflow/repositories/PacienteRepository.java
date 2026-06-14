package br.com.regis.medflow.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.regis.medflow.entities.Paciente;
import br.com.regis.medflow.enums.StatusPaciente;

public interface PacienteRepository extends JpaRepository<Paciente, Long>{

	      List<Paciente> findByStatus(StatusPaciente status);
	      
	      Optional<Paciente> findByIdentidade(String identidade);
	      
	      boolean existsByIdentidade(String identidade);
	      
	      boolean existsByIdentidadeAndIdNot(String identidade, Long id);
	
}
