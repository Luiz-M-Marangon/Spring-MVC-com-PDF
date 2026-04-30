package com.example.SpringAula2.repository;

import com.example.SpringAula2.model.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
}

