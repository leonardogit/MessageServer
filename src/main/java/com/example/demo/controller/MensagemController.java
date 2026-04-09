package com.example.demo.controller;

import com.example.demo.dto.MensagemDTO;
import com.example.demo.entity.Mensagem;
import com.example.demo.service.MensagemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/mensagens")
public class MensagemController {

    @Autowired
    private MensagemService service;

    @PostMapping
    public Mensagem salvar(@RequestBody MensagemDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<Mensagem> listar() {
        return service.listar();
    }

    @PostMapping("/upload-excel")
    public String uploadExcel(@RequestParam("file") MultipartFile file) {
        service.salvarExcel(file);
        return "Excel processado com sucesso!";
    }
}
