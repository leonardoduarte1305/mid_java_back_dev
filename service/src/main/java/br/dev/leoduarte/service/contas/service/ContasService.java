package br.dev.leoduarte.service.contas.service;

import br.dev.leoduarte.service.contas.entity.Conta;
import br.dev.leoduarte.service.contas.entity.Movimento;
import br.dev.leoduarte.service.contas.mapper.ContasMapper;
import br.dev.leoduarte.service.contas.repository.ContasRepository;
import br.dev.leoduarte.service.contas.service.eventobjects.TransferenciaRealizadaNotificationEvent;
import br.dev.leoduarte.service.contas.validations.MovimentacaoValidator;
import br.dev.leoduarte.service.server.model.ContaCreationRequest;
import br.dev.leoduarte.service.server.model.ContaCreationResponse;
import br.dev.leoduarte.service.server.model.MovimentacaoResponse;
import br.dev.leoduarte.service.server.model.TransferenciaRequest;
import br.dev.leoduarte.service.server.model.TransferenciaResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static br.dev.leoduarte.service.exceptions.ErrorMessages.CONTA_INEXISTENTE;
import static br.dev.leoduarte.service.exceptions.ErrorMessages.NAO_EXISTEM_MOVIMENTACOES_PARA_A_CONTA_INFORMADA;
import static java.util.List.of;

@Service
@RequiredArgsConstructor
public class ContasService {

    private final ContasMapper mapper;

    private final ContasRepository repository;

    private final MovimentacaoValidator validator;

    private final ApplicationEventPublisher publisher;

    @Transactional
    public ContaCreationResponse createConta(ContaCreationRequest request) {
        Conta novaConta = mapper.toEntity(request);

        // Como é usado @PrePersist para derivar o saldoAtual do saldoInicial recebido foi necessário para a devida persistencia
        repository.saveAndFlush(novaConta);
        return mapper.toResponse(novaConta);
    }

    @Transactional
    public TransferenciaResponse transferirFundos(TransferenciaRequest request) {
        Conta contaOrigem = getContaByIdOrElseThrow(request.getIdContaOrigem());
        Conta contaDestino = getContaByIdOrElseThrow(request.getIdContaDestino());

        validator.validaTransferencia(contaOrigem, contaDestino, request.getValor());

        contaOrigem.debitar(request.getValor(), contaDestino);
        contaDestino.creditar(request.getValor(), contaOrigem);

        repository.saveAll(of(contaOrigem, contaDestino));

        publisher.publishEvent(getTransferenciaRealizadaEvent(contaOrigem, contaDestino, request.getValor()));

        return new TransferenciaResponse(contaOrigem.getSaldoAtual());
    }

    private TransferenciaRealizadaNotificationEvent getTransferenciaRealizadaEvent(Conta contaOrigem, Conta contaDestino, BigDecimal valor) {
        return new TransferenciaRealizadaNotificationEvent(contaOrigem.getNome(), valor, contaDestino.getNome());
    }


    private Conta getContaByIdOrElseThrow(@Positive Long idConta) {
        return repository.findById(idConta)
                .orElseThrow(() -> new EntityNotFoundException(CONTA_INEXISTENTE.format(idConta)));
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoResponse> getMovimentacoes(Long id) {
        getContaByIdOrElseThrow(id);

        List<Movimento> output = repository.findMovimentacoesByContaId(id)
                .orElseThrow(() -> new EntityNotFoundException(NAO_EXISTEM_MOVIMENTACOES_PARA_A_CONTA_INFORMADA.format(id)));

        return output.stream()
                .map(mapper::toMovimentacaoResponse)
                .toList();
    }

}
