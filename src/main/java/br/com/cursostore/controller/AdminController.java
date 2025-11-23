package br.com.cursostore.controller;

import br.com.cursostore.model.CursoDTO;
import br.com.cursostore.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final CursoService cursoService;

    public AdminController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("cursos", cursoService.listarCursos());
        return "admin/dashboard";
    }

    @GetMapping("/cursos/novo")
    public String formularioNovo(Model model) {
        model.addAttribute("curso", new CursoDTO());
        model.addAttribute("acao", "Novo");
        return "admin/form";
    }

    @PostMapping("/cursos")
    public String cadastrarCurso(@Valid @ModelAttribute("curso") CursoDTO cursoDTO,
                                 BindingResult bindingResult,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("acao", "Novo");
            return "admin/form";
        }
        cursoService.cadastrarCurso(cursoDTO);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/cursos/{id}/editar")
    public String formularioEditar(@PathVariable Long id, Model model) {
        CursoDTO dto = cursoService.buscarPorId(id);
        if (dto == null) {
            return "redirect:/admin/dashboard";
        }
        model.addAttribute("curso", dto);
        model.addAttribute("acao", "Editar");
        return "admin/form";
    }

    @PostMapping("/cursos/{id}/editar")
    public String atualizarCurso(@PathVariable Long id,
                                 @Valid @ModelAttribute("curso") CursoDTO cursoDTO,
                                 BindingResult bindingResult,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("acao", "Editar");
            return "admin/form";
        }
        cursoService.atualizarCurso(id, cursoDTO);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/cursos/{id}/remover")
    public String removerCurso(@PathVariable Long id) {
        cursoService.removerCurso(id);
        return "redirect:/admin/dashboard";
    }


    @PostMapping("/api/cursos")
    @ResponseBody
    public ResponseEntity<CursoDTO> apiCadastrar(@RequestBody CursoDTO dto) {
        CursoDTO salvo = cursoService.cadastrarCurso(dto);
        return ResponseEntity.ok(salvo);
    }

    @PutMapping("/api/cursos/{id}")
    @ResponseBody
    public ResponseEntity<CursoDTO> apiAtualizar(@PathVariable Long id,
                                                 @RequestBody CursoDTO dto) {
        CursoDTO atualizado = cursoService.atualizarCurso(id, dto);
        return atualizado == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/api/cursos/{id}")
    @ResponseBody
    public ResponseEntity<Void> apiRemover(@PathVariable Long id) {
        cursoService.removerCurso(id);
        return ResponseEntity.noContent().build();
    }
}