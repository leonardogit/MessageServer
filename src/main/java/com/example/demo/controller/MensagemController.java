package com.example.demo.controller;

import com.example.demo.dto.MensagemDTO;
import com.example.demo.entity.Mensagem;
import com.example.demo.service.MensagemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mensagens")
public class MensagemController {

    @Autowired
    private MensagemService service;

    @PostMapping
    public Mensagem salvar(@Valid @RequestBody MensagemDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<Mensagem> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Mensagem buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
}
