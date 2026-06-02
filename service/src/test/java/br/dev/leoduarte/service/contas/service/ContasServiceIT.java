package br.dev.leoduarte.service.contas.service;

import br.dev.leoduarte.service.server.model.ContaCreationRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;

import java.math.BigDecimal;

import static br.dev.leoduarte.service.server.ContasApi.PATH_CREATE_CONTA;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ContasServiceIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Criação de conta retorna 201")
    void criaContaCorretamente() throws Exception {
        long id = 1L;
        String nome = "Conta com saldo positivo";
        BigDecimal saldoInicial = new BigDecimal("999.05");
        ContaCreationRequest contaRequest = createContaValida(id, nome, saldoInicial);

        RequestBuilder request = post(PATH_CREATE_CONTA)
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(contaRequest));

        mockMvc.perform(request)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.nome").value(nome))
                .andExpect(jsonPath("$.saldoInicial").value(saldoInicial));
    }

    @Test
    @DisplayName("Não permite cadastrar conta com saldo negativo")
    void naoPermiteContaComSaldoNegativo() throws Exception {
        long id = 1L;
        String nome = "Conta com saldo negativo";
        BigDecimal saldoInicial = new BigDecimal("-999.05");
        ContaCreationRequest contaRequest = createContaValida(id, nome, saldoInicial);

        RequestBuilder request = post(PATH_CREATE_CONTA)
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(contaRequest));

        mockMvc.perform(request)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].campo").value("saldoInicial"))
                .andExpect(jsonPath("$[0].erro").value("must be greater than or equal to 0"));
    }

    private ContaCreationRequest createContaValida(long id, String nome, BigDecimal saldoInicial) {
        ContaCreationRequest contaRequest = new ContaCreationRequest();
        contaRequest.setId(id);
        contaRequest.setNome(nome);
        contaRequest.setSaldoInicial(saldoInicial);
        return contaRequest;
    }

}