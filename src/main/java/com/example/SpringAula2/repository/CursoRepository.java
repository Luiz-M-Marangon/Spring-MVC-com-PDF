package com.example.SpringAula2.repository;

import com.example.SpringAula2.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
