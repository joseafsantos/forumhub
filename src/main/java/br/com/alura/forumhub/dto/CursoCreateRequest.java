package br.com.alura.forumhub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CursoCreateRequest {

    @NotBlank
    @Size(min = 2, max = 120)
    private String nome;

    @NotBlank
    @Size(min = 2, max = 50)
    private String categoria;

    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }

    public void setNome(String nome) { this.nome = nome; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}
