package br.com.regis.medflow.dtos;
//dados que chegam no cadastro/atualização

import java.time.LocalDate;

import br.com.regis.medflow.enums.SexoPaciente;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PacienteRequestDTO {

	 @NotBlank (message = "O nome do paciente é obrigatório.")
	 private String nome;
     
	 @NotNull (message = "A data de nascimento é obrigatória.")
	 private LocalDate dataNascimento;
     
	 @NotNull (message = "O sexo do paciente é obrigatório.")
	 private  SexoPaciente sexo;
     
	 private  String telefone;
     
     @NotBlank (message = "A identidade é obrigatório.")
     private String identidade;
     
     
     
     
     				//getters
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
	               
	               
	               //setters
	               public void setNome(String nome) {
					this.nome = nome;
				   }
	               public void setDataNascimento(LocalDate dataNascimento) {
					this.dataNascimento = dataNascimento;
				   }
	               public void setSexo(SexoPaciente sexo) {
					this.sexo = sexo;
				   }
	               public void setTelefone(String telefone) {
					this.telefone = telefone;
				   }
	               public void setIdentidade(String identidade) {
					this.identidade = identidade;
				   }
	               
}
