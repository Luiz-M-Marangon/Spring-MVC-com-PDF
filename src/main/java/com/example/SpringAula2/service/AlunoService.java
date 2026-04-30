package com.example.SpringAula2.service;


import com.example.SpringAula2.model.Aluno;
import com.example.SpringAula2.model.Curso;
import com.example.SpringAula2.model.Projeto;
import com.example.SpringAula2.repository.CursoRepository;
import com.example.SpringAula2.repository.ProjetoRepository;
import com.example.SpringAula2.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private ProjetoRepository projetoRepository;

    public Aluno salvar(Aluno aluno) {
        if (aluno.getCurso() != null && aluno.getCurso().getId() != null) {
            Curso curso = cursoRepository.findById(aluno.getCurso().getId())
                    .orElseThrow(() -> new RuntimeException("Curso não encontrada: " + aluno.getCurso().getId()));
            aluno.setCurso(curso);
        } else {
            aluno.setCurso(null);
        }

        if (aluno.getProjetos() != null && !aluno.getProjetos().isEmpty()) {
            List<Projeto> projetosCompletos = aluno.getProjetos().stream()
                    .map(f -> projetoRepository.findById(f.getId())
                            .orElseThrow(() -> new RuntimeException("Projeto não encontrado: " + f.getId())))
                    .collect(Collectors.toList());
            aluno.setProjetos(projetosCompletos);
        } else {
            aluno.setProjetos(null);
        }

        return alunoRepository.save(aluno);
    }

    public Aluno atualizar(Long id, Aluno novoAluno) {
        return alunoRepository.findById(id).map(alunoExistente -> {
            alunoExistente.setNome(novoAluno.getNome());
            alunoExistente.setEmail(novoAluno.getEmail());

            if (novoAluno.getCurso() != null && novoAluno.getCurso().getId() != null) {
                Curso curso = cursoRepository.findById(novoAluno.getCurso().getId())
                        .orElseThrow(() -> new RuntimeException("Curso não encontrada: " + novoAluno.getCurso().getId()));
                alunoExistente.setCurso(curso);
            } else {
                alunoExistente.setCurso(null);
            }

            if (novoAluno.getProjetos() != null && !novoAluno.getProjetos().isEmpty()) {
                List<Projeto> projetos = novoAluno.getProjetos().stream()
                        .map(f -> projetoRepository.findById(f.getId())
                                .orElseThrow(() -> new RuntimeException("Projeto não encontrado: " + f.getId())))
                        .collect(Collectors.toList());
                alunoExistente.setProjetos(projetos);
            } else {
                alunoExistente.setProjetos(null);
            }

            return alunoRepository.save(alunoExistente);
        }).orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
    }

    public Page<Aluno> listarPaginado(Pageable pageable) {
        return alunoRepository.findAll(pageable);
    }


    public Optional<Aluno> buscarPorId(Long id) {
        return alunoRepository.findById(id);
    }

    public void deletar(Long id) {
        alunoRepository.deleteById(id);
    }
}
