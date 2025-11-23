package br.com.cursostore.dao;

import br.com.cursostore.entity.CursoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoJpaDao extends JpaRepository<CursoEntity, Long> {
}