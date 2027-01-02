package com.warley.school.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.warley.school.entities.Turma;
import com.warley.school.entities.enums.Turno;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TurmaDTO {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;
    @NotBlank(message = "O código da turma é obrigatório")
    private String codigo;
    @NotBlank(message = "O nome da turma é obrigatório")
    private String nome;
    @NotNull(message = "O ano da turma é obrigatório")
    @Min(value = 2000, message = "O ano da turma deve ser a partir de 2000")
    @Max(value = 2100, message = "O ano da turma deve ser ate 2100")
    private Integer anoLetivo;
    @NotNull(message = "O turno é obrigatório")
    private Turno turno;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Boolean ativo;

    public TurmaDTO() {
    }

    public TurmaDTO(Long id, String codigo, String nome, Integer anoLetivo, Turno turno, Boolean ativo) {
        this.id = id;
        this.codigo = codigo;
        this.nome = nome;
        this.anoLetivo = anoLetivo;
        this.turno = turno;
        this.ativo = ativo;
    }

    public TurmaDTO(Turma entity) {
        this.id = entity.getId();
        this.codigo = entity.getCodigo();
        this.nome = entity.getNome();
        this.anoLetivo = entity.getAnoLetivo();
        this.turno = entity.getTurno();
        this.ativo = entity.getAtivo();
    }

    public Long getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public Integer getAnoLetivo() {
        return anoLetivo;
    }

    public Turno getTurno() {
        return turno;
    }

    public Boolean getAtivo() {
        return ativo;
    }
}
