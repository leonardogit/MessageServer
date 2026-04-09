package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
public class Mensagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mensagem;
    private String remetente;
    private String destinatario;
    private Long numeroDestinatario;

    public Long getId() {
        return id;
    }

    public String getMensagem() {
        return mensagem;
    }

    public String getRemetente() {
        return remetente;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public Long getNumeroDestinatario(){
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

    public void setNumeroDestinatario(Long numeroDestinatario){
        this.numeroDestinatario = numeroDestinatario;
    }
}
