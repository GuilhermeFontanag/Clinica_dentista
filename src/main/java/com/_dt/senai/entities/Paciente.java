package com._dt.senai.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

@Entity
public class Paciente {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;
    @NotBlank(message = "insira seu nome por favor")
    private String nome;
    @CPF(message = "insira algum cpf valido")
    private String cpf;
    @Email(message = "insira algum email valido")
    private String email;
    @NotBlank(message = "insira algum numero de telefone")
    private String telefone;
    @Past(message = "insira uma data valida")
    private LocalDate data_nascimento;

    private String convenio;

    private String observacoes_clinicas;

    public Paciente(Integer id, String nome, String cpf, String email, String telefone, LocalDate data_nascimento, String convenio, String observacoes_clinicas) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.data_nascimento = data_nascimento;
        this.convenio = convenio;
        this.observacoes_clinicas = observacoes_clinicas;
    }

    public Paciente() {}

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

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public LocalDate getData_nascimento() {
        return data_nascimento;
    }

    public void setData_nascimento(LocalDate data_nascimento) {
        this.data_nascimento = data_nascimento;
    }

    public String getConvenio() {
        return convenio;
    }

    public void setConvenio(String convenio) {
        this.convenio = convenio;
    }

    public String getObservacoes_clinicas() {
        return observacoes_clinicas;
    }

    public void setObservacoes_clinicas(String observacoes_clinicas) {
        this.observacoes_clinicas = observacoes_clinicas;
    }
}
