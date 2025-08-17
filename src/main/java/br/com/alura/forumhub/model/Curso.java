package br.com.alura.forumhub.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cursos", uniqueConstraints = {
        @UniqueConstraint(name = "uk_cursos_nome", columnNames = "nome")
})
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=120)
    private String nome;

    @Column(nullable=false, length=120)
    private String categoria;

    public Curso() {}

    public Curso(String nome, String categoria) {
        this.nome = nome;
        this.categoria = categoria;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }

    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}
