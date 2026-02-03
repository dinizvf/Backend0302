package com.sistemaEscola.Entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Curso")

public class Curso {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String nome;
	private int carga_h;
	private String descricao;
	
	public Curso () {
	}
	
	public Curso (Long id, String nome, int carga_h, String descricao) {
		this.id = id;
		this.nome = nome;
		this.carga_h = carga_h;
		this.descricao = descricao;
	}

	public Long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public int getCarga_h() {
		return carga_h;
	}

	public String getDescricao() {
		return descricao;
	}
	
	
}
