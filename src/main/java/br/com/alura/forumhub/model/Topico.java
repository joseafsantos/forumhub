package br.com.alura.forumhub.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "topicos")
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=160)
    private String titulo;

    @Column(nullable=false, length=4000)
    private String mensagem;

    @Column(nullable=false)
    private Instant dataCriacao;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=20)
    private TopicStatus status = TopicStatus.ABERTO;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_topico_autor"))
    private Usuario autor;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_topico_curso"))
    private Curso curso;

    public Topico() {}

    public Topico(String titulo, String mensagem, Usuario autor, Curso curso) {
        this.titulo = titulo;
        this.mensagem = mensagem;
        this.autor = autor;
        this.curso = curso;
        this.dataCriacao = Instant.now();
        this.status = TopicStatus.ABERTO;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getMensagem() { return mensagem; }
    public Instant getDataCriacao() { return dataCriacao; }
    public TopicStatus getStatus() { return status; }
    public Usuario getAutor() { return autor; }
    public Curso getCurso() { return curso; }

    public void setId(Long id) { this.id = id; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
    public void setDataCriacao(Instant dataCriacao) { this.dataCriacao = dataCriacao; }
    public void setStatus(TopicStatus status) { this.status = status; }
    public void setAutor(Usuario autor) { this.autor = autor; }
    public void setCurso(Curso curso) { this.curso = curso; }
}
