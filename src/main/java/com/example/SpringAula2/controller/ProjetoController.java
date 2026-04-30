package com.example.SpringAula2.controller;

import com.example.SpringAula2.model.Projeto;
import com.example.SpringAula2.service.ProjetoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/projetos")
public class ProjetoController {

    @Autowired
    private ProjetoService projetoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("projetos", projetoService.listarTodos());
        return "projetos/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("projeto", new Projeto());
        return "projetos/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Projeto projeto) {
        if (projeto.getId() != null) {
            projetoService.atualizar(projeto.getId(), projeto);
        } else {
            projetoService.salvar(projeto);
        }
        return "redirect:/projetos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Projeto projeto = projetoService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Projeto inválido: " + id));
        model.addAttribute("projeto", projeto);
        return "projetos/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        projetoService.deletar(id);
        return "redirect:/projetos";
    }
}

