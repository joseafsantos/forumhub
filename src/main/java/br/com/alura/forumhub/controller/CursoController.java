package br.com.alura.forumhub.controller;

import br.com.alura.forumhub.dto.CursoCreateRequest;
import br.com.alura.forumhub.model.Curso;
import br.com.alura.forumhub.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @PostMapping
    public ResponseEntity<Curso> create(@Valid @RequestBody CursoCreateRequest req) {
        Curso curso = cursoService.createCurso(req);
        return ResponseEntity.created(URI.create("/cursos/" + curso.getId())).body(curso);
    }
}
