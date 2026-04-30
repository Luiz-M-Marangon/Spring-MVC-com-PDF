package com.example.SpringAula2.controller;

import com.example.SpringAula2.model.Aluno;
import com.example.SpringAula2.service.CursoService;
import com.example.SpringAula2.service.ProjetoService;
import com.example.SpringAula2.service.AlunoService;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/alunos")
public class AlunoController {

    @Autowired
    private AlunoService alunoService;
    @Autowired
    private ProjetoService projetoService;
    @Autowired
    private CursoService cursoService;

    @GetMapping
    public String listarAlunos(@RequestParam(defaultValue = "0") int page, Model model) {
        Pageable pageable = PageRequest.of(page, 20, Sort.by("id").ascending());
        Page<Aluno> pagina = alunoService.listarPaginado(pageable);
        model.addAttribute("alunos", pagina);
        return "alunos/lista";
    }



    @GetMapping("/novo")
    public String novoAluno(Model model) {
        Aluno aluno = new Aluno();
        aluno.setProjetos(new ArrayList<>());
        model.addAttribute("aluno", aluno);
        model.addAttribute("cursos", cursoService.listarTodas());
        model.addAttribute("projetos", projetoService.listarTodos());
        return "alunos/form";
    }


    @GetMapping("/editar/{id}")
    public String editarAluno(@PathVariable Long id, Model model) {
        Aluno aluno = alunoService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        model.addAttribute("aluno", aluno);
        model.addAttribute("cursos", cursoService.listarTodas());
        model.addAttribute("projetos", projetoService.listarTodos());
        return "alunos/form";
    }


    @PostMapping("/salvar")
    public String salvarAluno(@ModelAttribute Aluno aluno) {
        if (aluno.getId() != null) {
            alunoService.atualizar(aluno.getId(), aluno);
        } else {
            alunoService.salvar(aluno);
        }
        return "redirect:/alunos";
    }

    @GetMapping("/excluir/{id}")
    public String excluirAluno(@PathVariable Long id) {
        alunoService.deletar(id);
        return "redirect:/alunos";
    }

    @GetMapping("/pdf")
    public void gerarPdf(HttpServletResponse response) throws IOException, DocumentException {
        long inicio = System.currentTimeMillis();

        Pageable pageable = PageRequest.of(0, 1000, Sort.by("id").ascending());
        List<Aluno> alunos = alunoService.listarPaginado(pageable).getContent();

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=alunos.pdf");

        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, response.getOutputStream());
        document.open();

        Font tituloFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
        Paragraph titulo = new Paragraph("Lista de Alunos (Gerado no Backend)", tituloFont);
        titulo.setAlignment(Element.ALIGN_CENTER);
        document.add(titulo);
        document.add(new Paragraph(" "));

        for (Aluno p : alunos) {
            String email = p.getEmail() != null ? p.getEmail() : "Sem email";

            String linha = String.format("ID: %d | Nome: %s | Email: %s",
                    p.getId(), p.getNome(), email);

            document.add(new Paragraph(linha));
        }

        long fim = System.currentTimeMillis();
        long duracao = fim - inicio;

        response.setHeader("X-Tempo-Geracao", duracao + "ms");

        document.close();

        System.out.println("Tempo de geração do PDF (BackEnd): " + duracao + " ms");
    }


    @GetMapping("/json")
    @ResponseBody
    public List<Aluno> getAlunosJson() {
        Pageable pageable = PageRequest.of(0, Integer.MAX_VALUE, Sort.by("id").ascending());
        return alunoService.listarPaginado(pageable).getContent();
    }

}
