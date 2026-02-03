package com.sistemaEscola.Entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "Matricula")
public class Matricula {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)

Long id;
String data;
int matricula;
String status;

public Matricula () {
}

public Matricula (Long id, String data, int matricula, String status) {
	this.id = id;
	this.data = data;
	this.matricula = matricula;
	this.status = status;
}

public Long getId() {
	return id;
}

public String getData() {
	return data;
}

public int getMatricula() {
	return matricula;
}

public String getStatus() {
	return status;
}

}

