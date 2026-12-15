package br.com.apiteste.project.model;

import jakarta.persistence.Id;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;

@Entity //diz que é uma entidade
@Table(name = "user") //fala kqual o caminho desta tabela
public class User {
	@Id //fala que abaixo temos um id
	@GeneratedValue(strategy = GenerationType.IDENTITY) //aqui dizemos que será gerado id autoincremental
	@Column(name = "id")//especifica qual a coluna
	private Integer id;
	@Column(name = "nome", length = 200, nullable = false)//especifica qual a coluna
	private String nome;
	@Column(name = "username", length = 200, nullable = true)
	private String userName;
	@Column(name = "email", length = 200)
	private String email;
	@Column(name = "senha", columnDefinition = "TEXT", nullable = false)
	private String senha;
	@Column(name = "telefone", length = 200)
	private String telefone;
	public Integer getId() {

		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	
	
}
