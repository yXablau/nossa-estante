package br.com.pedro.nossa_estante.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Estante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    private String nome;
    @Column(nullable = false, unique = true, length = 20)
    private String codigoConvite;
    private LocalDateTime dataCriacao;

    public Estante(String nome, String codigoConvite){
        this.nome = nome;
        this.codigoConvite = codigoConvite;
        this.dataCriacao = LocalDateTime.now();
    }
    protected Estante(){

    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigoConvite() {
        return codigoConvite;
    }

    public void setCodigoConvite(String codigoConvite) {
        this.codigoConvite = codigoConvite;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
