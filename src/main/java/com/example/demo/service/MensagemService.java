package com.example.demo.service;

import com.example.demo.dto.MensagemDTO;
import com.example.demo.entity.Mensagem;
import com.example.demo.repository.MensagemRepository;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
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

    public void salvarExcel(MultipartFile file) {

        try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {

            Sheet sheet = workbook.getSheetAt(0);
            List<Mensagem> mensagens = new ArrayList<>();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);
                if (row == null) continue;

                Mensagem msg = new Mensagem();

                msg.setMensagem(row.getCell(0).getStringCellValue());
                msg.setRemetente(row.getCell(1).getStringCellValue());
                msg.setDestinatario(row.getCell(2).getStringCellValue());

                mensagens.add(msg);
            }

            repository.saveAll(mensagens);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao processar Excel");
        }
    }

    public List<Mensagem> listar() {
        return repository.findAll();
    }
}