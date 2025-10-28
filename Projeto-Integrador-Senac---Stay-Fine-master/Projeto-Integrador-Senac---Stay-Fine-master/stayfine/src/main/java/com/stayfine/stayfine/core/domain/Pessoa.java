package com.stayfine.stayfine.core.domain;

import java.time.OffsetDateTime;

public class Pessoa {
    private Long id;
    private String name;
    private String email;
    private String telefone;
    private OffsetDateTime dataRegistro;
    private OffsetDateTime dataAtualizacao;
    private String status;
    private String username;
    private String senha;

    public Pessoa() {
    }

    public Pessoa(Long id, String name, String email, String telefone, OffsetDateTime dataRegistro, OffsetDateTime dataAtualizacao, String username, String status, String senha) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.telefone = telefone;
        this.dataRegistro = dataRegistro;
        this.dataAtualizacao = dataAtualizacao;
        this.username = username;
        this.status = status;
        this.senha = senha;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public OffsetDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(OffsetDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }

    public OffsetDateTime getDataRegistro() {
        return dataRegistro;
    }

    public void setDataRegistro(OffsetDateTime dataRegistro) {
        this.dataRegistro = dataRegistro;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
