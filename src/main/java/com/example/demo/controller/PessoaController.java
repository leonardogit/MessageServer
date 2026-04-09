package com.example.demo.controller;

import com.example.demo.dto.PessoaDTO;
import com.example.demo.entity.Pessoa;
import com.example.demo.repository.PessoaRepository;
import com.example.demo.service.PessoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    @Autowired
    private PessoaService service;

    @PostMapping
    public Pessoa salvar(@RequestBody PessoaDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<Pessoa> listar() {
        return service.listar();
    }
}
