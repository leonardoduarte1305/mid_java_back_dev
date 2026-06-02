package br.dev.leoduarte.service.contas.validations;

import br.dev.leoduarte.service.contas.entity.Conta;
import br.dev.leoduarte.service.exceptions.BusinessException;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

import static br.dev.leoduarte.service.exceptions.ErrorMessages.CONTA_NAO_POSSUI_SALDO_PARA_TRANSFERENCIA;
import static br.dev.leoduarte.service.exceptions.ErrorMessages.IMPOSSIVEL_TRANSFERIR_PARA_MESMA_CONTA;
import static org.springframework.http.HttpStatus.BAD_REQUEST;

@Component
public class MovimentacaoValidations {

    public void possuiSaldoParaTransferencia(Conta contaOrigem, BigDecimal valor) {
        boolean possui = contaOrigem.possuiSaldoParaTransferir(valor);

        if (!possui) {
            throw new BusinessException(CONTA_NAO_POSSUI_SALDO_PARA_TRANSFERENCIA.format(contaOrigem.getId()), BAD_REQUEST);
        }
    }

    public void naoPermiteTransferirParaMesmaConta(Long idContaOrigem, Long idContaDestino) {
        if (idContaOrigem.equals(idContaDestino)) {
            throw new BusinessException(IMPOSSIVEL_TRANSFERIR_PARA_MESMA_CONTA.getMessage(), BAD_REQUEST);
        }
    }

}
