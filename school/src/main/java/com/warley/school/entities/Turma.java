package com.warley.school.entities;

import com.warley.school.entities.enums.Turno;
import jakarta.persistence.*;

@Entity
@Table(name = "tb_turma")
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false, updatable = false)
    private String codigo;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false)
    private Integer anoLetivo;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Turno turno;
    @Column(nullable = false)
    private Boolean ativo;

    public Turma() {
    }

    public Turma(String codigo, String nome, Integer anoLetivo, Turno turno, Boolean ativo) {
        this.codigo = codigo;
        this.nome = nome;
        this.anoLetivo = anoLetivo;
        this.turno = turno;
        this.ativo = ativo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getAnoLetivo() {
        return anoLetivo;
    }

    public void setAnoLetivo(Integer anoLetivo) {
        this.anoLetivo = anoLetivo;
    }

    public Turno getTurno() {
        return turno;
    }

    public void setTurno(Turno turno) {
        this.turno = turno;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
}
