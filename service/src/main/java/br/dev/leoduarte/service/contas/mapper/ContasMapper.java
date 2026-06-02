package br.dev.leoduarte.service.contas.mapper;

import br.dev.leoduarte.service.contas.entity.Conta;
import br.dev.leoduarte.service.server.model.ContaCreationRequest;
import br.dev.leoduarte.service.server.model.ContaCreationResponse;
import org.mapstruct.Mapper;

@Mapper
public interface ContasMapper {

    Conta toEntity(ContaCreationRequest contaCreationRequest);

    ContaCreationResponse toResponse(Conta conta);

}
