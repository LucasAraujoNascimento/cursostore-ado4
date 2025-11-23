package br.com.cursostore.service;

import br.com.cursostore.dao.CursoJpaDao;
import br.com.cursostore.entity.CursoEntity;
import br.com.cursostore.model.CursoDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CursoServiceImpl implements CursoService {

    private final CursoJpaDao cursoJpaDao;

    public CursoServiceImpl(CursoJpaDao cursoJpaDao) {
        this.cursoJpaDao = cursoJpaDao;
    }

    @Override
    public CursoDTO cadastrarCurso(CursoDTO dto) {
        CursoEntity salvo = cursoJpaDao.save(dto.paraEntidade());
        return CursoDTO.deEntidade(salvo);
    }

    @Override
    public CursoDTO atualizarCurso(Long id, CursoDTO dto) {
        CursoEntity existente = cursoJpaDao.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setNome(dto.getNome());
        existente.setDescricao(dto.getDescricao());
        existente.setCargaHoraria(dto.getCargaHoraria());
        existente.setPreco(dto.getPreco());
        CursoEntity salvo = cursoJpaDao.save(existente);
        return CursoDTO.deEntidade(salvo);
    }

    @Override
    public List<CursoDTO> listarCursos() {
        return cursoJpaDao.findAll()
                .stream()
                .map(CursoDTO::deEntidade)
                .collect(Collectors.toList());
    }

    @Override
    public CursoDTO buscarPorId(Long id) {
        CursoEntity e = cursoJpaDao.findById(id).orElse(null);
        return e == null ? null : CursoDTO.deEntidade(e);
    }

    @Override
    public void removerCurso(Long id) {
        cursoJpaDao.deleteById(id);
    }
}