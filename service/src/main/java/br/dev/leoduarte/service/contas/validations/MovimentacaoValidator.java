package br.dev.leoduarte.service.contas.validations;

import br.dev.leoduarte.service.contas.entity.Conta;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class MovimentacaoValidator {

    private final MovimentacaoValidations validations;

    public void validaTransferencia(Conta contaOrigem, Conta contaDestino, BigDecimal valor) {
        validations.possuiSaldoParaTransferencia(contaOrigem, valor);
        validations.naoPermiteTransferirParaMesmaConta(contaOrigem.getId(), contaDestino.getId());
    }

}
