package br.dev.leoduarte.service.contas.service;

import br.dev.leoduarte.service.contas.entity.Conta;
import br.dev.leoduarte.service.contas.mapper.ContasMapper;
import br.dev.leoduarte.service.contas.repository.ContasRepository;
import br.dev.leoduarte.service.server.model.ContaCreationRequest;
import br.dev.leoduarte.service.server.model.ContaCreationResponse;
import br.dev.leoduarte.service.server.model.Movimentacao;
import br.dev.leoduarte.service.server.model.TransferenciaRequest;
import br.dev.leoduarte.service.server.model.TransferenciaResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContasService {

    private final ContasMapper mapper;

    private final ContasRepository repository;

    @Transactional
    public ContaCreationResponse createConta(ContaCreationRequest request) {
        Conta novaConta = mapper.toEntity(request);
        repository.save(novaConta);
        return mapper.toResponse(novaConta);
    }

    @Transactional
    public TransferenciaResponse transferirFundos(TransferenciaRequest request) {
        // TODO implementar tranferencia de fundos
        return null;
    }

    @Transactional(readOnly = true)
    public List<Movimentacao> getMovimentacoes(Long id) {
        // TODO implementar busca de movimentacoes
        return null;
    }

}
