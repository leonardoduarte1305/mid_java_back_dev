package br.dev.leoduarte.service.contas.controller;

import br.dev.leoduarte.service.server.model.ContaCreationRequest;
import br.dev.leoduarte.service.server.model.TransferenciaRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;

import java.math.BigDecimal;

import static br.dev.leoduarte.service.exceptions.ErrorMessages.CONTA_NAO_POSSUI_SALDO_PARA_TRANSFERENCIA;
import static br.dev.leoduarte.service.server.ContasApi.PATH_CREATE_CONTA;
import static br.dev.leoduarte.service.server.ContasApi.PATH_TRANSFERIR_FUNDOS;
import static java.lang.Double.parseDouble;
import static java.math.BigDecimal.valueOf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ContasControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @ParameterizedTest
    @ValueSource(strings = {"0", "0.0", "999.99", "1000.0"})
    @DisplayName("Criação de conta com saldos >= 0 retornam 201")
    void criaContaCorretamenteComSaldosPermitidos(String valor) throws Exception {
        long id = 1L;
        String nome = "Conta com saldo positivo";
        BigDecimal saldoInicial = valueOf(parseDouble(valor));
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

    @Test
    @DisplayName("Realiza transferência corretamente")
    void realizaTransferenciaCorretamente() throws Exception {
        // Cria a conta de origem
        ContaCreationRequest contaOrigem = createContaValida(1L, "Conta de Origem", new BigDecimal("2000.0"));
        postCriaConta(contaOrigem);

        // Cria a conta de destino
        ContaCreationRequest contaDestino = createContaValida(2L, "Conta de Destino", new BigDecimal("2000.0"));
        postCriaConta(contaDestino);

        var transferenciaRequest = new TransferenciaRequest(1L, 2L, new BigDecimal("500.0"));

        mockMvc.perform(
                        post(PATH_TRANSFERIR_FUNDOS)
                                .contentType("application/json")
                                .content(objectMapper.writeValueAsString(transferenciaRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.saldoAtual").value(new BigDecimal("1500.0")));
    }

    @Test
    @DisplayName("Não deve transferir se saldo insuficiente")
    void deveLancarExceptionQuandoSaldoInsuficiente() throws Exception {
        // Cria a conta de origem
        ContaCreationRequest contaOrigem = createContaValida(1L, "Conta de Origem", new BigDecimal("50.0"));
        postCriaConta(contaOrigem);

        // Cria a conta de destino
        ContaCreationRequest contaDestino = createContaValida(2L, "Conta de Destino", new BigDecimal("2000.0"));
        postCriaConta(contaDestino);

        var transferenciaRequest = new TransferenciaRequest(1L, 2L, new BigDecimal("500.0"));

        mockMvc.perform(
                        post(PATH_TRANSFERIR_FUNDOS)
                                .contentType("application/json")
                                .content(objectMapper.writeValueAsString(transferenciaRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$").value(CONTA_NAO_POSSUI_SALDO_PARA_TRANSFERENCIA.format(1L)));

    }

    private void postCriaConta(ContaCreationRequest contaOrigem) throws Exception {
        mockMvc.perform(post(PATH_CREATE_CONTA)
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(contaOrigem)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.saldoInicial").value(contaOrigem.getSaldoInicial()));
    }

    private ContaCreationRequest createContaValida(Long id, String nome, BigDecimal saldoInicial) {
        ContaCreationRequest contaRequest = new ContaCreationRequest();
        contaRequest.setId(id);
        contaRequest.setNome(nome);
        contaRequest.setSaldoInicial(saldoInicial);
        return contaRequest;
    }

}