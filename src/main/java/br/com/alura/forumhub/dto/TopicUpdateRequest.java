package br.com.alura.forumhub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TopicUpdateRequest {
    @NotBlank @Size(min=3, max=160)
    private String titulo;

    @NotBlank @Size(min=3, max=4000)
    private String mensagem;

    public String getTitulo() { return titulo; }
    public String getMensagem() { return mensagem; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
}
