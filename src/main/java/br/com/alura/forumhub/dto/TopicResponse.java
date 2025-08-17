package br.com.alura.forumhub.dto;

import br.com.alura.forumhub.model.TopicStatus;

import java.time.Instant;

public class TopicResponse {
    private Long id;
    private String titulo;
    private String mensagem;
    private Instant dataCriacao;
    private TopicStatus status;
    private String autorNome;
    private String cursoNome;

    public TopicResponse(Long id, String titulo, String mensagem, Instant dataCriacao,
                         TopicStatus status, String autorNome, String cursoNome) {
        this.id = id;
        this.titulo = titulo;
        this.mensagem = mensagem;
        this.dataCriacao = dataCriacao;
        this.status = status;
        this.autorNome = autorNome;
        this.cursoNome = cursoNome;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getMensagem() { return mensagem; }
    public Instant getDataCriacao() { return dataCriacao; }
    public TopicStatus getStatus() { return status; }
    public String getAutorNome() { return autorNome; }
    public String getCursoNome() { return cursoNome; }
}
