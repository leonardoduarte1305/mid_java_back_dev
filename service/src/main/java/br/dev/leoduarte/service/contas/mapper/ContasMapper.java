package br.dev.leoduarte.service.contas.mapper;

import br.dev.leoduarte.service.contas.entity.Conta;
import br.dev.leoduarte.service.contas.entity.Movimento;
import br.dev.leoduarte.service.server.model.ContaCreationRequest;
import br.dev.leoduarte.service.server.model.ContaCreationResponse;
import br.dev.leoduarte.service.server.model.MovimentacaoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface ContasMapper {

    @Mapping(target = "saldoAtual", source = "saldoInicial")
    Conta toEntity(ContaCreationRequest contaCreationRequest);

    ContaCreationResponse toResponse(Conta conta);

    MovimentacaoResponse toMovimentacaoResponse(Movimento movimentacao);

}
