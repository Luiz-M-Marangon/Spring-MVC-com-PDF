package com.example.SpringAula2.controller;

import com.example.SpringAula2.model.Curso;
import com.example.SpringAula2.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @GetMapping
    public String listarCursos(Model model) {
        model.addAttribute("cursos", cursoService.listarTodas());
        return "cursos/lista";
    }

    @GetMapping("/nova")
    public String novaCurso(Model model) {
        model.addAttribute("curso", new Curso());
        return "cursos/form";
    }

    @PostMapping("/salvar")
    public String salvarCurso(@ModelAttribute Curso curso) {
        if (curso.getId() != null) {
            cursoService.atualizar(curso.getId(), curso);
        } else {
            cursoService.salvar(curso);
        }
        return "redirect:/cursos";
    }

    @GetMapping("/editar/{id}")
    public String editarCurso(@PathVariable Long id, Model model) {
        Curso curso = cursoService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Curso inválida: " + id));
        model.addAttribute("curso", curso);
        return "cursos/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluirCurso(@PathVariable Long id) {
        cursoService.deletar(id);
        return "redirect:/cursos";
    }
}
