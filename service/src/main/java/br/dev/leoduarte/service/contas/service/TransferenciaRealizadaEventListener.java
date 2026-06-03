package br.dev.leoduarte.service.contas.service;

import br.dev.leoduarte.service.contas.service.eventobjects.TransferenciaRealizadaNotificationEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Slf4j
@Component
@RequiredArgsConstructor
public class TransferenciaRealizadaEventListener {

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMPLETION)
    public void handle(TransferenciaRealizadaNotificationEvent event) {
        log.info("{} -> Sua transferência de R$ {} para {} foi enviada.", event.remetente(), event.valor(), event.destinatario());
        log.info("{} -> Você recebeu uma transferência de R$ {} de {}.", event.destinatario(), event.valor(), event.remetente());
    }

}
