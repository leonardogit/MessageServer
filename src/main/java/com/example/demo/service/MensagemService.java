package com.example.demo.service;

import com.example.demo.dto.MensagemDTO;
import com.example.demo.entity.Mensagem;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.MensagemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MensagemService {

    @Autowired
    private MensagemRepository repository;

    public Mensagem salvar(MensagemDTO dto) {

        Mensagem mensagem = new Mensagem();
        mensagem.setMensagem(dto.getMensagem());
        mensagem.setRemetente(dto.getRemetente());
        mensagem.setDestinatario(dto.getDestinatario());
        mensagem.setNumeroDestinatario(dto.getNumeroDestinatario());

        return repository.save(mensagem);
    }

    public List<Mensagem> listar() {
        return repository.findAll();
    }

    public Mensagem buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mensagem não encontrada para id=" + id));
    }
}
