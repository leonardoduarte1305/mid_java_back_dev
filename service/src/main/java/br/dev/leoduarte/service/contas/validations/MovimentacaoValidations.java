package br.dev.leoduarte.service.contas.validations;

import br.dev.leoduarte.service.contas.entity.Conta;
import br.dev.leoduarte.service.exceptions.BusinessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

import static br.dev.leoduarte.service.exceptions.ErrorMessages.CONTA_NAO_POSSUI_SALDO_PARA_TRANSFERENCIA;

@Component
public class MovimentacaoValidations {

    public void possuiSaldoParaTransferencia(Conta contaOrigem, BigDecimal valor) {
        boolean possui = contaOrigem.possuiSaldoParaTransferir(valor);

        if (!possui) {
            throw new BusinessException(CONTA_NAO_POSSUI_SALDO_PARA_TRANSFERENCIA.format(contaOrigem.getId()), HttpStatus.BAD_REQUEST);
        }
    }

}
