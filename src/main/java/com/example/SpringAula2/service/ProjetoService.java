package com.example.SpringAula2.service;

import com.example.SpringAula2.model.Projeto;
import com.example.SpringAula2.repository.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjetoService {

    @Autowired
    private ProjetoRepository projetoRepository;

    public List<Projeto> listarTodos() {
        return projetoRepository.findAll();
    }

    public Optional<Projeto> buscarPorId(Long id) {
        return projetoRepository.findById(id);
    }

    public Projeto salvar(Projeto projeto) {
        return projetoRepository.save(projeto);
    }

    public Projeto atualizar(Long id, Projeto novoProjeto) {
        return projetoRepository.findById(id).map(projetoExistente -> {
            projetoExistente.setTitulo(novoProjeto.getTitulo());
            projetoExistente.setDescricao(novoProjeto.getDescricao());
            return projetoRepository.save(projetoExistente);
        }).orElseThrow(() -> new RuntimeException("Projeto não encontrado"));
    }

    public void deletar(Long id) {
        projetoRepository.deleteById(id);
    }
}
