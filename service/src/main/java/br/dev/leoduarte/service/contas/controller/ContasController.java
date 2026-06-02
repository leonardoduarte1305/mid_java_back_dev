package br.dev.leoduarte.service.contas.controller;

import br.dev.leoduarte.service.contas.service.ContasService;
import br.dev.leoduarte.service.server.ContasApi;
import br.dev.leoduarte.service.server.model.ContaCreationRequest;
import br.dev.leoduarte.service.server.model.ContaCreationResponse;
import br.dev.leoduarte.service.server.model.MovimentacaoResponse;
import br.dev.leoduarte.service.server.model.TransferenciaRequest;
import br.dev.leoduarte.service.server.model.TransferenciaResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ContasController implements ContasApi {

    private final ContasService service;

    @Override
    public ResponseEntity<ContaCreationResponse> createConta(ContaCreationRequest request) {
        ContaCreationResponse output = service.createConta(request);
        return ResponseEntity.status(201).body(output);
    }

    @Override
    public ResponseEntity<TransferenciaResponse> transferirFundos(TransferenciaRequest request) {
        TransferenciaResponse output = service.transferirFundos(request);
        return ResponseEntity.ok(output);
    }

    @Override
    public ResponseEntity<List<MovimentacaoResponse>> getMovimentacoes(Long id) {
        List<MovimentacaoResponse> output = service.getMovimentacoes(id);
        return ResponseEntity.ok(output);
    }

}
