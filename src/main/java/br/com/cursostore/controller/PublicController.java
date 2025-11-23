package br.com.cursostore.controller;

import br.com.cursostore.model.CursoDTO;
import br.com.cursostore.service.CursoService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class PublicController {

    private final CursoService cursoService;

    public PublicController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping("/")
    public String inicio() {
        return "redirect:/cursos";
    }

    @GetMapping("/cursos")
    public String listarCursosPublico(Model model) {
        model.addAttribute("cursos", cursoService.listarCursos());
        return "public/index";
    }

    @GetMapping("/cursos/{id}")
    public String detalheCurso(@PathVariable Long id, Model model) {
        CursoDTO dto = cursoService.buscarPorId(id);
        if (dto == null) {
            return "redirect:/cursos";
        }
        model.addAttribute("curso", dto);
        return "public/detalhe.html";
    }

    @GetMapping("/api/cursos")
    @ResponseBody
    public List<CursoDTO> apiListar() {
        return cursoService.listarCursos();
    }

    @GetMapping("/api/cursos/{id}")
    @ResponseBody
    public ResponseEntity<CursoDTO> apiBuscar(@PathVariable Long id) {
        CursoDTO dto = cursoService.buscarPorId(id);
        return dto == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(dto);
    }
}