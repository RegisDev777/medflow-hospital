package br.com.regis.medflow.dtos;
//Dados que a API devolve


import java.time.LocalDate;
import java.time.LocalDateTime;

import br.com.regis.medflow.entities.Paciente;
import br.com.regis.medflow.enums.SexoPaciente;
import br.com.regis.medflow.enums.StatusPaciente;

public class PacienteResponseDTO {

	private Long id;	
	private String nome;	
	private LocalDate dataNascimento;	
	private SexoPaciente sexo;	
	private String telefone;
	private String identidade;	
	private StatusPaciente status;	
	private LocalDateTime dataCadastro;
	
	
			//construtor
			public PacienteResponseDTO(Paciente paciente) {
		        this.id = paciente.getId();
		        this.nome = paciente.getNome();
		        this.dataNascimento = paciente.getDataNascimento();
		        this.sexo = paciente.getSexo();
		        this.telefone = paciente.getTelefone();
		        this.identidade = paciente.getIdentidade();
		        this.status = paciente.getStatus();
		        this.dataCadastro = paciente.getDataCadastro();
		    }
	
	
	
	          //getters
              public Long getId() {
				return id;
			   }
			  public String getNome() {
				return nome;
			   }
			  public LocalDate getDataNascimento() {
				return dataNascimento;
			   }
			  public SexoPaciente getSexo() {
				return sexo;
			   }
			  public String getTelefone() {
				return telefone;
			   }
			  public String getIdentidade() {
				return identidade;
			   }
			  public StatusPaciente getStatus() {
				return status;
			   }
			  public LocalDateTime getDataCadastro() {
				return dataCadastro;
			}
			  
			  
	
	
	
	
}
