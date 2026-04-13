package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MensagemControllerErrorHandlingTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveRetornar404QuandoMensagemNaoExiste() throws Exception {
        mockMvc.perform(get("/mensagens/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Mensagem não encontrada para id=999"));
    }

    @Test
    void deveRetornar422QuandoPayloadInvalido() throws Exception {
        String payloadInvalido = """
                {
                  "mensagem": "",
                  "remetente": "",
                  "destinatario": "João",
                  "numeroDestinatario": -1
                }
                """;

        mockMvc.perform(post("/mensagens")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payloadInvalido))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.status").value(422))
                .andExpect(jsonPath("$.message").value("Falha de validação na requisição"))
                .andExpect(jsonPath("$.details").isArray());
    }
}
