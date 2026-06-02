package br.dev.leoduarte.service.contas.entity.enumx;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TipoMovimento {

    DEBITO("Débito"),

    CREDITO("Crédito");

    private final String description;

}
