package br.dev.leoduarte.service.exceptions;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorMessages implements MessageFormatter {

    CONTA_INEXISTENTE("Conta com id: \"%s\" não existe ou não foi encontrada."),

    CONTA_NAO_POSSUI_SALDO_PARA_TRANSFERENCIA("Conta id: \"%s\" não possui saldo suficiente para esta transferência.");

    private final String message;
}
