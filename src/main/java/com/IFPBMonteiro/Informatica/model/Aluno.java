package com.IFPBMonteiro.Informatica.model;

import jakarta.persistence.*;

/* @Entity: indica que a classe será mapeada para uma tabela
no banco de dados, utilizando o JPA. */
@Entity
public class Aluno {

    // @Id: identifica o atributo que será a chave primária (ID) da tabela.
    @Id
    /* @GeneratedValue: define que o ID será gerado automaticamente.
    GenerationType.IDENTITY: utiliza a geração automática de ID pelo banco de dados. */
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int faltas;
    private String nome;
    private double nota;



    public Aluno(){

    }

    public Aluno(String nome, int faltas, double nota){
        this.faltas = faltas;
        this.nome = nome;
        this.nota = nota;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public int getFaltas() {
        return faltas;
    }

    public void setFaltas(int faltas) {
        this.faltas = faltas;
    }
}
