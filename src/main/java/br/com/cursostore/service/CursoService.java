package br.com.cursostore.service;

import br.com.cursostore.model.CursoDTO;

import java.util.List;

public interface CursoService {
    CursoDTO cadastrarCurso(CursoDTO dto);
    CursoDTO atualizarCurso(Long id, CursoDTO dto);
    List<CursoDTO> listarCursos();
    CursoDTO buscarPorId(Long id);
    void removerCurso(Long id);
}