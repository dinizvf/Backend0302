package com.sistemaEscola.Entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "Matricula")
public class Endereco {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)

Long id;
String rua;
int numero;
String bairro;
String cidade;

public Endereco () {
}

public Endereco (Long id, String rua, int numero, String bairro, String cidade) {
	this.id = id;
	this.rua = rua;
	this.numero = numero;
	this.bairro = bairro;
	this.cidade = cidade;
}

public Long getId() {
	return id;
}

public String getRua() {
	return rua;
}

public int getNumero() {
	return numero;
}

public String getBairro() {
	return bairro;
}

public String getCidade() {
	return cidade;
}

}

