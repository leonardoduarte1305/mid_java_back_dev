package br.dev.leoduarte.service.contas.service.eventobjects;

import java.math.BigDecimal;

public record TransferenciaRealizadaNotificationEvent(String remetente,
                                                      BigDecimal valor,
                                                      String destinatario) {
}
