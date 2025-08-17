package br.com.alura.forumhub.controller;

import br.com.alura.forumhub.dto.TopicCreateRequest;
import br.com.alura.forumhub.dto.TopicResponse;
import br.com.alura.forumhub.dto.TopicUpdateRequest;
import br.com.alura.forumhub.model.Usuario;
import br.com.alura.forumhub.service.TopicService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicController {

    private final TopicService topicService;

    public TopicController(TopicService topicService) {
        this.topicService = topicService;
    }

    @GetMapping
    public ResponseEntity<List<TopicResponse>> list() {
        return ResponseEntity.ok(topicService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(topicService.getById(id));
    }

    @PostMapping
    public ResponseEntity<TopicResponse> create(@Valid @RequestBody TopicCreateRequest req,
                                                @AuthenticationPrincipal Usuario user) {
        TopicResponse created = topicService.create(req, user);
        return ResponseEntity.created(URI.create("/topicos/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicResponse> update(@PathVariable Long id,
                                                @Valid @RequestBody TopicUpdateRequest req,
                                                @AuthenticationPrincipal Usuario user) {
        return ResponseEntity.ok(topicService.update(id, req, user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id,
                                       @AuthenticationPrincipal Usuario user) {
        topicService.delete(id, user);
        return ResponseEntity.ok().build();
    }
}
