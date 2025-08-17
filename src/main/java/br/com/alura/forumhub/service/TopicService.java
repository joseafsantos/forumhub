package br.com.alura.forumhub.service;

import br.com.alura.forumhub.dto.TopicCreateRequest;
import br.com.alura.forumhub.dto.TopicResponse;
import br.com.alura.forumhub.dto.TopicUpdateRequest;
import br.com.alura.forumhub.model.Curso;
import br.com.alura.forumhub.model.Topico;
import br.com.alura.forumhub.model.Usuario;
import br.com.alura.forumhub.repository.CursoRepository;
import br.com.alura.forumhub.repository.TopicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TopicService {

    private final TopicoRepository topicoRepository;
    private final CursoRepository cursoRepository;

    public TopicService(TopicoRepository topicoRepository, CursoRepository cursoRepository) {
        this.topicoRepository = topicoRepository;
        this.cursoRepository = cursoRepository;
    }

    public List<TopicResponse> listAll() {
        return topicoRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public TopicResponse getById(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico não encontrado"));
        return mapToResponse(topico);
    }

    public TopicResponse create(TopicCreateRequest req, Usuario autor) {
        // Busca o curso pelo nome, ou cria se não existir
        Curso curso = cursoRepository.findByNome(req.getNomeCurso())
                .orElseGet(() -> {
                    Curso novoCurso = new Curso();
                    novoCurso.setNome(req.getNomeCurso());
                    novoCurso.setCategoria("Não informada"); // Categoria padrão
                    return cursoRepository.save(novoCurso);
                });

        Topico topico = new Topico(req.getTitulo(), req.getMensagem(), autor, curso);
        topicoRepository.save(topico);

        return mapToResponse(topico);
    }

    public TopicResponse update(Long id, TopicUpdateRequest req, Usuario user) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico não encontrado"));

        if (!topico.getAutor().getId().equals(user.getId())) {
            throw new RuntimeException("Usuário não autorizado");
        }

        topico.setTitulo(req.getTitulo());
        topico.setMensagem(req.getMensagem());
        topicoRepository.save(topico);

        return mapToResponse(topico);
    }

    public void delete(Long id, Usuario user) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico não encontrado"));

        if (!topico.getAutor().getId().equals(user.getId())) {
            throw new RuntimeException("Usuário não autorizado");
        }

        topicoRepository.delete(topico);
    }

    private TopicResponse mapToResponse(Topico topico) {
        return new TopicResponse(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getDataCriacao(),
                topico.getStatus(),
                topico.getAutor().getNome(),
                topico.getCurso().getNome()
        );
    }
}
