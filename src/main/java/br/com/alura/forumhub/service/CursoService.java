package br.com.alura.forumhub.service;

import br.com.alura.forumhub.dto.CursoCreateRequest;
import br.com.alura.forumhub.model.Curso;
import br.com.alura.forumhub.repository.CursoRepository;
import org.springframework.stereotype.Service;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public Curso createCurso(CursoCreateRequest req) {
        Curso curso = new Curso();
        curso.setNome(req.getNome());
        curso.setCategoria(req.getCategoria());
        return cursoRepository.save(curso);
    }
}
