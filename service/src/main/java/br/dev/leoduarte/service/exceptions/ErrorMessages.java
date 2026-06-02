package br.dev.leoduarte.service.exceptions;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorMessages implements MessageFormatter {

    CONTA_INEXISTENTE("Conta com id: \"%s\" não existe ou não foi encontrada."),

    NAO_EXISTEM_MOVIMENTACOES_PARA_A_CONTA_INFORMADA("Conta com id: \"%s\" não possui movimentações."),

    CONTA_NAO_POSSUI_SALDO_PARA_TRANSFERENCIA("Conta id: \"%s\" não possui saldo suficiente para esta transferência."),

    IMPOSSIVEL_TRANSFERIR_PARA_MESMA_CONTA("Não se pode transferir para a mesma conta.");

    private final String message;
}
