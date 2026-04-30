package com.example.SpringAula2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;

    @ManyToOne
    @JsonIgnoreProperties("alunos")
    @JoinColumn(name = "curso_id")
    private Curso curso;

    @ManyToMany
    @JsonIgnoreProperties("alunos")
    @JoinTable(
            name = "aluno_projeto",
            joinColumns = @JoinColumn(name = "aluno_id"),
            inverseJoinColumns = @JoinColumn(name = "projeto_id")
    )
    private List<Projeto> projetos;

    @Override
    public String toString() {
        return "Aluno{id=" + id + ", nome='" + nome + "', email=" + email + "}";
    }
}