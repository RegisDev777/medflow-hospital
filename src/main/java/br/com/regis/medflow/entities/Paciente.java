package br.com.regis.medflow.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import br.com.regis.medflow.enums.SexoPaciente;
import br.com.regis.medflow.enums.StatusPaciente;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "paciente")
public class Paciente {

	
	 
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
	 
	 @Column(nullable = false)
	 private String nome;
	 
	 @Column(nullable = false)
	 private LocalDate dataNascimento;
	 
	 @Enumerated(EnumType.STRING)
	 @Column(nullable = false)
	 private SexoPaciente sexo;
	 
	 private String telefone;
	
	 @Column(name = "doc_Identidade", nullable = false, unique = true)
	 private String identidade;
	 
	 @Enumerated(EnumType.STRING)
	 @Column(nullable = false)
	 private StatusPaciente status;
	 
	 @Column(name = "data_cadastro", nullable = false)
	 private LocalDateTime dataCadastro;
	 
	 
	  
	 			
	 			@PrePersist
	 			public void prePersit() {
	 				/*
	 				 * Antes de cadastrar um novo paciente no banco,
	 				 * o sistema verifica se o status está vazio/null.
	 				 * 
	 				 * Se estiver vazio, define como ATIVO.
	 				 * Se já tiver algum status, mantém o status atual.
	 				 */
	 				this.status = this.status == null ? StatusPaciente.ATIVO : this.status;
	 				
	 				  /*
	 			     * Define automaticamente a data e hora do cadastro
	 			     * no momento em que o paciente é salvo pela primeira vez.
	 			     */
	 				this.dataCadastro = LocalDateTime.now();
	 			}



                //CONSTRUTOR VAZIO
				public Paciente() {
				}
	 
				
				
				//getter
				public long getId() {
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
			    public void setStatus(StatusPaciente status) {
					this.status = status;
				}
			    public void setDataCadastro(LocalDateTime dataCadastro) {
					this.dataCadastro = dataCadastro;
				}
	 			
	
	
	
	
}
