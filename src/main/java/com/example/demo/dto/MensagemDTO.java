package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class MensagemDTO {

    @NotBlank(message = "mensagem é obrigatória")
    @Size(max = 500, message = "mensagem deve ter no máximo 500 caracteres")
    private String mensagem;

    @NotBlank(message = "remetente é obrigatório")
    private String remetente;

    @NotBlank(message = "destinatario é obrigatório")
    private String destinatario;

    @NotNull(message = "numeroDestinatario é obrigatório")
    @Positive(message = "numeroDestinatario deve ser maior que zero")
    private Long numeroDestinatario;

    public String getMensagem() {
        return mensagem;
    }

    public String getRemetente() {
        return remetente;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public Long getNumeroDestinatario() {
        return numeroDestinatario;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public void setRemetente(String remetente) {
        this.remetente = remetente;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public void setNumeroDestinatario(Long numeroDestinatario) {
        this.numeroDestinatario = numeroDestinatario;
    }
}
