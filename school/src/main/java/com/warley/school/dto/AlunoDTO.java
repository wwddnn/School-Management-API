package com.warley.school.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.warley.school.entities.Aluno;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

public class AlunoDTO {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY) //controla a visibilidade do atributo na API. bom para campos gerados pelo sistema.
    private Long id;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY) //controla a visibilidade do atributo na API. bom para campos gerados pelo sistema.
    private String matricula;
    @NotBlank(message = "O nome é obrigatório")
    private String nome;
    @Past(message = "A data de nascimento deve ser anterior a data atual")
    @NotNull(message = "A data de nascimento é obrigatória")
    private LocalDate dataNascimento;
    @Email(message = "Digite um formato válido de email")
    private String email;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY) //controla a visibilidade do atributo na API. bom para campos gerados pelo sistema.
    private Boolean ativo;

    public AlunoDTO() {
    }

    public AlunoDTO(Long id, String matricula, String nome, LocalDate dataNascimento, String email, Boolean ativo) {
        this.id = id;
        this.matricula = matricula;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.ativo = ativo;
    }

    public AlunoDTO(Aluno entity) {
        id = entity.getId();
        matricula = entity.getMatricula();
        nome = entity.getNome();
        dataNascimento = entity.getDataNascimento();
        email = entity.getEmail();
        ativo = entity.getAtivo();
    }

    public Long getId() {
        return id;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getEmail() {
        return email;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    @Override
    public String toString() {
        return "AlunoDTO{" +
                "id=" + id +
                ", matricula='" + matricula + '\'' +
                ", nome='" + nome + '\'' +
                ", dataNascimento=" + dataNascimento +
                ", email='" + email + '\'' +
                ", ativo=" + ativo +
                '}';
    }
}
