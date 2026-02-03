package com.sistemaEscola.Entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "Turma")
public class Turma {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	Long id;
	int cod;
	int ano;
	String periodo;
	
	public Turma () {
	}
	public Turma (Long id, int cod, int ano, String periodo) {
		this.id = id;
		this.cod = cod;
		this.ano = ano;
		this.periodo = periodo;
		
	}
	public Long getId() {
		return id;
	}
	public int getCod() {
		return cod;
	}
	public int getAno() {
		return ano;
	}
	public String getPeriodo() {
		return periodo;
	}
	

}
